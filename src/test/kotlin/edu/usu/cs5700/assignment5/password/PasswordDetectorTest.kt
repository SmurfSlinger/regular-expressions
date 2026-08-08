package edu.usu.cs5700.assignment5.password

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class PasswordDetectorTest {

    private val detector = PasswordDetector()

    @ParameterizedTest
    @ValueSource(
        strings = [
            "aaaaH!aa",
            "1234567*9J",
            "asdpoihj;loikjasdf;ijp;lij2309jasd;lfkm20ij@aH",
            "A!aaaaaa",
            "aaaa!aaA",
            "aaaaaaaA!b"
        ]
    )
    fun `valid passwords`(input: String) {
        assertTrue(detector.matches(input), "expected valid: $input")
    }

    @ParameterizedTest
    @ValueSource(
        strings = [
            "",
            "a",
            "aaaaaaa!",
            "aaaHaaaaa",
            "Abbbbbbb!",
            "aaaaaaaa",
            "aaaa!aaa",
            "AAAAaaaa",
            "aaaaHaa!",
            "A!aaaaa",
            "12345678!"
        ]
    )
    fun `invalid passwords`(input: String) {
        assertFalse(detector.matches(input), "expected invalid: '$input'")
    }

    @Test
    fun `length checked outside state machine`() {
        assertFalse(detector.matches("A!aaaaa")) // 7 chars
        assertTrue(detector.matches("A!aaaaaa")) // 8 chars, valid shape
        // short but would otherwise transition into both-not-last-special
        assertFalse(detector.matches("A!b"))
    }

    @Test
    fun `none state transitions`() {
        assertTrue(PasswordNoneState.next("A") === PasswordCapitalOnlyState)
        assertTrue(PasswordNoneState.next("!") === PasswordSpecialLastState)
        assertTrue(PasswordNoneState.next("x") === PasswordNoneState)
        assertFalse(PasswordNoneState.isAccepting())
    }

    @Test
    fun `capital then special ends last-special`() {
        assertTrue(PasswordCapitalOnlyState.next("!") === PasswordBothLastSpecialState)
        assertFalse(PasswordBothLastSpecialState.isAccepting())
        assertTrue(PasswordBothLastSpecialState.next("a") === PasswordBothNotLastSpecialState)
        assertTrue(PasswordBothNotLastSpecialState.isAccepting())
    }

    @Test
    fun `special first then uppercase accepts`() {
        assertTrue(PasswordSpecialLastState.next("A") === PasswordBothNotLastSpecialState)
        assertTrue(PasswordSpecialNotLastState.next("A") === PasswordBothNotLastSpecialState)
        assertTrue(PasswordSpecialNotLastState.next("!") === PasswordSpecialLastState)
    }

    @Test
    fun `ending on special after both rejects`() {
        assertTrue(PasswordBothNotLastSpecialState.next("*") === PasswordBothLastSpecialState)
        assertFalse(PasswordBothLastSpecialState.isAccepting())
    }
}
