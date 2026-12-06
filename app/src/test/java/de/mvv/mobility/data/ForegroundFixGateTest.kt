package de.mvv.mobility.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ForegroundFixGateTest {
    @Test fun stoppedObserverCannotDeliverToNewObserver() {
        val delivered = mutableListOf<String>()
        val observerA = ForegroundFixGate<String> { delivered.add("A:$it") }
        observerA.offer("first")
        assertTrue(observerA.stop())
        assertFalse(observerA.stop())

        val observerB = ForegroundFixGate<String> { delivered.add("B:$it") }
        observerA.offer("late")
        observerB.offer("fresh")
        observerA.offer("later")
        assertEquals(listOf("A:first", "B:fresh"), delivered)
    }

    @Test fun stoppingOneObserverDoesNotDisableAnother() {
        val delivered = mutableListOf<Int>()
        val a = ForegroundFixGate<Int> { delivered.add(it) }
        val b = ForegroundFixGate<Int> { delivered.add(it) }
        a.stop()
        a.offer(1)
        b.offer(2)
        assertEquals(listOf(2), delivered)
    }
}
