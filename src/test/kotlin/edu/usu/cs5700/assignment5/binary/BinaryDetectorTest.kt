package edu.usu.cs5700.assignment5.binary

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class BinaryDetectorTest {

    private val detector = BinaryDetector()

    @ParameterizedTest
    @ValueSource(
        strings = [
            "1",
            "11",
            "101",
            "111111",
            "10011010001",
            "1000001"
        ]
    )
    fun `valid binary`(input: String) {
        assertTrue(detector.matches(input), "expected valid: $input")
    }

    @ParameterizedTest
    @ValueSource(
        strings = [
            "",
            "0",
            "01",
            "10",
            "1000010",
            "100a01",
            "2",
            "1010",
            "1 1"
        ]
    )
    fun `invalid binary`(input: String) {
        assertFalse(detector.matches(input), "expected invalid: '$input'")
    }

    @Test
    fun `start requires one`() {
        assertTrue(BinaryStartState.next("1") === BinaryLastOneState)
        assertTrue(BinaryStartState.next("0") === BinaryDeadState)
        assertFalse(BinaryStartState.isAccepting())
        assertTrue(BinaryLastOneState.isAccepting())
    }

    @Test
    fun `ending zero is not accepting`() {
        val afterZero = BinaryLastOneState.next("0")
        assertTrue(afterZero === BinaryLastZeroState)
        assertFalse(BinaryLastZeroState.isAccepting())
        assertTrue(BinaryLastZeroState.next("1") === BinaryLastOneState)
    }

    @Test
    fun `invalid token enters dead`() {
        assertTrue(BinaryLastOneState.next("2") === BinaryDeadState)
        assertTrue(BinaryDeadState.next("1") === BinaryDeadState)
    }
}
