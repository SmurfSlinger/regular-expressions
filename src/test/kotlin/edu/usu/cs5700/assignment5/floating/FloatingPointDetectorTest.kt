package edu.usu.cs5700.assignment5.floating

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class FloatingPointDetectorTest {

    private val detector = FloatingPointDetector()

    @ParameterizedTest
    @ValueSource(
        strings = [
            "1.0",
            "123.34",
            "0.20000",
            "12349871234.12340981234098",
            ".123",
            ".0",
            "0.0",
            "9.999"
        ]
    )
    fun `valid floats`(input: String) {
        assertTrue(detector.matches(input), "expected valid: $input")
    }

    @ParameterizedTest
    @ValueSource(
        strings = [
            "",
            ".",
            "0",
            "123",
            "123.",
            "123.123.",
            "123.02a",
            "012.4",
            "00.1",
            "01.2",
            "0..1",
            "1..0",
            "-1.0",
            "+1.0",
            "1. 0"
        ]
    )
    fun `invalid floats`(input: String) {
        assertFalse(detector.matches(input), "expected invalid: '$input'")
    }

    @Test
    fun `start transitions`() {
        assertTrue(FloatStartState.next(".") === FloatNeedFractionDigitState)
        assertTrue(FloatStartState.next("0") === FloatLeadingZeroState)
        assertTrue(FloatStartState.next("7") === FloatIntegerDigitsState)
        assertTrue(FloatStartState.next("a") === FloatDeadState)
    }

    @Test
    fun `leading zero requires period`() {
        assertTrue(FloatLeadingZeroState.next(".") === FloatNeedFractionDigitState)
        assertTrue(FloatLeadingZeroState.next("1") === FloatDeadState)
        assertFalse(FloatLeadingZeroState.isAccepting())
    }

    @Test
    fun `need fraction then accept`() {
        assertTrue(FloatNeedFractionDigitState.next("5") === FloatFractionDigitsState)
        assertTrue(FloatNeedFractionDigitState.next(".") === FloatDeadState)
        assertTrue(FloatFractionDigitsState.isAccepting())
        assertTrue(FloatFractionDigitsState.next("0") === FloatFractionDigitsState)
        assertTrue(FloatFractionDigitsState.next("a") === FloatDeadState)
    }
}
