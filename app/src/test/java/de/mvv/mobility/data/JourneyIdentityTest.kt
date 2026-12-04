package de.mvv.mobility.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

/** #29: canonical journey identity must be stable, factual and non-forgeable. */
class JourneyIdentityTest {
    private fun sample() = JourneyOption(
        departure = "11:04", arrival = "11:20", summary = "S7 → 134",
        changes = 1, walkingMinutes = 3,
        lines = listOf("S7", "134"), products = listOf("S-Bahn", "Bus"),
        steps = listOf(
            JourneyStep(
                line = "134", product = "Bus", from = "Fürstenried West",
                to = "Bleibtreustraße", departure = "11:05", arrival = "11:18",
                walking = false, minutes = 13,
                fromStop = StopPosition(48.1, 11.5, "stop-a", "2"),
                toStop = StopPosition(48.2, 11.6, "stop-b", null),
                departureInstantMillis = 1_000L, arrivalInstantMillis = 2_000L
            ),
            JourneyStep(
                line = "", product = "Fuß", from = "Bleibtreustraße", to = "Ziel",
                departure = "11:18", arrival = "11:20", walking = true, minutes = 2
            )
        ),
        departureInstantMillis = 1_000L, arrivalInstantMillis = 2_000L
    )

    @Test fun reloadedEqualJourneyHasTheSameKey() {
        val original = sample()
        assertEquals(original.canonicalKey(), original.copy().canonicalKey())
    }

    @Test fun factualChangesProduceDifferentKeys() {
        val original = sample()
        val changes = listOf(
            original.copy(departureInstantMillis = 9L),
            original.copy(arrivalInstantMillis = 9L),
            original.copy(summary = "S7 → 135"),
            original.copy(walkingMinutes = 4),
            original.copy(lines = listOf("134", "S7")),
            original.copy(steps = original.steps.mapIndexed { index, step ->
                if (index == 0) step.copy(arrival = "11:19") else step
            }),
            original.copy(steps = original.steps.mapIndexed { index, step ->
                if (index == 0) step.copy(fromStop = step.fromStop?.copy(stopId = "other")) else step
            }),
            original.copy(steps = original.steps.mapIndexed { index, step ->
                if (index == 0) step.copy(fromStop = step.fromStop?.copy(platform = "1")) else step
            }),
            original.copy(steps = original.steps.mapIndexed { index, step ->
                if (index == 0) step.copy(fromStop = step.fromStop?.copy(latitude = 48.9)) else step
            })
        )
        changes.forEach { assertNotEquals(original.canonicalKey(), it.canonicalKey()) }
    }

    @Test fun separatorsInsideValuesCannotForgeEquality() {
        val a = sample().copy(lines = listOf("a|b", "c"))
        val b = sample().copy(lines = listOf("a", "b|c"))
        assertNotEquals(a.canonicalKey(), b.canonicalKey())
    }

    @Test fun absentAndEmptyValuesAreDistinguished() {
        val absent = sample().copy(steps = sample().steps.mapIndexed { index, step ->
            if (index == 0) step.copy(toStop = null) else step
        })
        val empty = sample().copy(steps = sample().steps.mapIndexed { index, step ->
            if (index == 0) step.copy(toStop = StopPosition(0.0, 0.0, "", "")) else step
        })
        assertNotEquals(absent.canonicalKey(), empty.canonicalKey())
    }
}
