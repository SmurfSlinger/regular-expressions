package edu.usu.cs5700.assignment5.integer

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class IntegerDetectorTest {

    private val detector = IntegerDetector()

    @ParameterizedTest
    @ValueSource(
        strings = [
            "1",
            "9",
            "10",
            "123",
            "3452342352434534524346"
        ]
    )
    fun `valid integers`(input: String) {
        assertTrue(detector.matches(input), "expected valid: $input")
    }

    @ParameterizedTest
    @ValueSource(
        strings = [
            "",
            "0",
            "00",
            "01",
            "0123",
            "132a",
            "-1",
            "+1",
            "1.0",
            "1 ",
            " 1"
        ]
    )
    fun `invalid integers`(input: String) {
        assertFalse(detector.matches(input), "expected invalid: '$input'")
    }

    @Test
    fun `start transitions`() {
        assertTrue(IntegerStartState.next("5") === IntegerDigitsState)
        assertTrue(IntegerStartState.next("0") === IntegerDeadState)
        assertTrue(IntegerStartState.next("a") === IntegerDeadState)
        assertFalse(IntegerStartState.isAccepting())
    }

    @Test
    fun `digits transitions`() {
        assertTrue(IntegerDigitsState.next("0") === IntegerDigitsState)
        assertTrue(IntegerDigitsState.next("9") === IntegerDigitsState)
        assertTrue(IntegerDigitsState.next(".") === IntegerDeadState)
        assertTrue(IntegerDigitsState.isAccepting())
    }

    @Test
    fun `dead stays dead`() {
        assertTrue(IntegerDeadState.next("1") === IntegerDeadState)
        assertFalse(IntegerDeadState.isAccepting())
    }
}
