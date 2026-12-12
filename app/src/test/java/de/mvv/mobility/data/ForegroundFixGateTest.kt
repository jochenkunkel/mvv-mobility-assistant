package de.mvv.mobility.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReference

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
    @Test fun inFlightCallbackMayFinishAfterStopButNoLaterOfferIsDelivered() {
        val entered = CountDownLatch(1)
        val release = CountDownLatch(1)
        val finished = CountDownLatch(1)
        val delivered = mutableListOf<String>()
        val failure = AtomicReference<Throwable?>()
        val gate = ForegroundFixGate<String> { value ->
            entered.countDown()
            check(release.await(5, TimeUnit.SECONDS)) { "Callback release timed out" }
            delivered.add(value)
        }
        val worker = Thread {
            try {
                gate.offer("already-started")
            } catch (error: Throwable) {
                failure.set(error)
            } finally {
                finished.countDown()
            }
        }
        worker.start()
        try {
            assertTrue("Callback did not enter", entered.await(5, TimeUnit.SECONDS))
            assertTrue(gate.stop())
        } finally {
            release.countDown()
        }
        assertTrue("Callback did not finish", finished.await(5, TimeUnit.SECONDS))
        failure.get()?.let { throw AssertionError("Callback failed", it) }
        gate.offer("late")
        assertEquals(listOf("already-started"), delivered)
    }
    @Test fun oldInFlightObserverCanCompleteAfterReplacementWithoutDisablingNewObserver() {
        val oldEntered = CountDownLatch(1)
        val releaseOld = CountDownLatch(1)
        val oldFinished = CountDownLatch(1)
        val oldDelivered = AtomicReference<String?>()
        val newDelivered = AtomicReference<String?>()
        val failure = AtomicReference<Throwable?>()
        val old = ForegroundFixGate<String> { value ->
            oldEntered.countDown()
            check(releaseOld.await(5, TimeUnit.SECONDS)) { "Old callback timed out" }
            oldDelivered.set(value)
        }
        val worker = Thread {
            try {
                old.offer("bus-A")
            } catch (error: Throwable) {
                failure.set(error)
            } finally {
                oldFinished.countDown()
            }
        }
        worker.start()
        try {
            assertTrue("Old callback did not enter", oldEntered.await(5, TimeUnit.SECONDS))
            assertTrue(old.stop())
            val current = ForegroundFixGate<String> { newDelivered.set(it) }
            current.offer("bus-B")
            old.offer("stale-after-stop")
            assertEquals("bus-B", newDelivered.get())
        } finally {
            releaseOld.countDown()
        }
        assertTrue("Old callback did not finish", oldFinished.await(5, TimeUnit.SECONDS))
        failure.get()?.let { throw AssertionError("Old callback failed", it) }
        assertEquals("bus-A", oldDelivered.get())
        assertEquals("bus-B", newDelivered.get())
    }

}
