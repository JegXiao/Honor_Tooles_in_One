package me.jegxiao.honortoolbox.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class VersionUtilsTest {

    @Test
    fun newerVersionIsGreater() {
        assertTrue(VersionUtils.compare("v1.5", "1.4") > 0)
    }

    @Test
    fun sameVersionWithDifferentPaddingIsEqual() {
        assertEquals(0, VersionUtils.compare("1.5.0", "v1.5"))
    }

    @Test
    fun multiDigitSegmentsAreComparedNumerically() {
        assertTrue(VersionUtils.compare("1.10", "1.9") > 0)
    }

    @Test
    fun olderVersionIsLess() {
        assertTrue(VersionUtils.compare("v1.4", "1.5") < 0)
    }
}