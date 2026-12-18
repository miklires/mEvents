package io.github.miklires.mevents.event;

import io.github.miklires.mevents.api.EventState;
import io.github.miklires.mevents.api.EventType;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;
import java.util.random.RandomGenerator;

import static org.junit.jupiter.api.Assertions.*;

class EventCoreTest {
    @Test
    void lifecycleRejectsSkippingStates() {
        var machine = new EventStateMachine();
        assertTrue(machine.canMove(EventState.SCHEDULED, EventState.PREPARING));
        assertTrue(machine.canMove(EventState.ACTIVE, EventState.COMPLETED));
        assertFalse(machine.canMove(EventState.SCHEDULED, EventState.ACTIVE));
        assertThrows(IllegalStateException.class,
                () -> machine.require(EventState.COMPLETED, EventState.ACTIVE));
    }

    @Test
    void selectionUsesWeights() {
        var a = new RewardDefinition("a", 90, List.of("say a"));
        var b = new RewardDefinition("b", 10, List.of("say b"));
        var definition = new EventDefinition("drop", "Drop", EventType.AIRDROP, "world",
                0, 64, 0, 20, 200, "ZOMBIE", 100, List.of(a, b));
        assertEquals(a, new RewardSelector(new Fixed(.89)).select(definition));
        assertEquals(b, new RewardSelector(new Fixed(.91)).select(definition));
    }

    @Test
    void unsafeRewardCommandsAreRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new RewardDefinition("bad", 1, List.of("/op Alex")));
        assertThrows(IllegalArgumentException.class,
                () -> new RewardDefinition("bad", 1, List.of("say ok\nstop")));
    }

    @Test
    void automaticScheduleMustOutliveEvent() {
        var reward = new RewardDefinition("ok", 1, List.of("say ok"));
        assertThrows(IllegalArgumentException.class, () -> new EventDefinition(
                "drop", "Drop", EventType.AIRDROP, "world", 0, 64, 0,
                100, 200, 0, "ZOMBIE", 100, 0, 0, 0,
                RandomArea.DISABLED, AirdropGuards.DISABLED,
                true, 20, 100, 0, List.of(reward)));
    }

    @Test
    void automaticScheduleCannotOverflowWhenJitterIsAdded() {
        var reward = new RewardDefinition("ok", 1, List.of("say ok"));
        assertThrows(IllegalArgumentException.class, () -> new EventDefinition(
                "drop", "Drop", EventType.AIRDROP, "world", 0, 64, 0,
                100, 200, 0, "ZOMBIE", 100, 0, 0, 0,
                RandomArea.DISABLED, AirdropGuards.DISABLED,
                true, 20, Long.MAX_VALUE, 1, List.of(reward)));
    }

    @Test
    void randomAreaAlwaysSelectsInsideConfiguredBounds() {
        var area = new RandomArea(true, -12, 7, 40, 45);
        var random = new Random(42);
        for (int attempt = 0; attempt < 500; attempt++) {
            var position = area.select(random, 900, 72, 900);
            assertTrue(position.x() >= -12 && position.x() <= 7);
            assertEquals(72, position.y());
            assertTrue(position.z() >= 40 && position.z() <= 45);
        }
    }

    @Test
    void guardConfigurationIsBounded() {
        assertThrows(IllegalArgumentException.class,
                () -> new GuardDefinition("ZOMBIE", 101, 20, "Guard"));
        assertThrows(IllegalArgumentException.class,
                () -> new AirdropGuards(true, 10, 4, List.of()));
    }

    record Fixed(double value) implements RandomGenerator {
        @Override public long nextLong() { return 0; }
        @Override public double nextDouble(double bound) { return value * bound; }
    }
}
