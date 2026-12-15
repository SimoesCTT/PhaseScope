package com.simoesctt.phasescope

import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.PI
import kotlin.math.sin

class CoherenceEngineTest {

    private fun sine(freqHz: Double, fs: Double, n: Int, phase: Double = 0.0) =
        DoubleArray(n) { sin(2.0 * PI * freqHz * it / fs + phase) }

    @Test
    fun identicalChannelsAreFullyCoherent() {
        val fs = 256.0
        val ch = sine(10.0, fs, 1024)
        val r = CoherenceEngine.analyze(arrayOf(ch, ch.copyOf()), fs, 8.0, 12.0)
        assertTrue("meanR was ${r.meanR}", r.meanR > 0.95)
        assertTrue("coherence was ${r.matrix[0][1]}", r.matrix[0][1] > 0.95)
    }

    @Test
    fun oppositePhaseChannelsHaveLowR() {
        val fs = 256.0
        val a = sine(10.0, fs, 1024, 0.0)
        val b = sine(10.0, fs, 1024, PI)
        val r = CoherenceEngine.analyze(arrayOf(a, b), fs, 8.0, 12.0)
        assertTrue("meanR was ${r.meanR}", r.meanR < 0.2)
    }
}
