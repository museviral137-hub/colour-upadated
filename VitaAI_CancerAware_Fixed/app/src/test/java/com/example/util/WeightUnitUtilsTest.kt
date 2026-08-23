package com.example.util

import org.junit.Assert.assertEquals
import org.junit.Test

class WeightUnitUtilsTest {

    @Test
    fun kgToLb_convertsStandardValues() {
        assertEquals(154.32, WeightUnitUtils.kgToLb(70.0), 0.01)
        assertEquals(180.78, WeightUnitUtils.kgToLb(82.0), 0.01)
        assertEquals(11.02, WeightUnitUtils.kgToLb(5.0), 0.01)
    }
}
