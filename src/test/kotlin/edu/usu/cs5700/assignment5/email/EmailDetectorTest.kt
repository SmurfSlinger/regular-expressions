package edu.usu.cs5700.assignment5.email

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class EmailDetectorTest {

    private val detector = EmailDetector()

    @ParameterizedTest
    @ValueSource(
        strings = [
            "a@b.c",
            "joseph.ditton@usu.edu",
            "{}*$.&$*(@*$%&.*&*",
            ".@x.y",
            "a.b.c@domain.ext"
        ]
    )
    fun `valid emails`(input: String) {
        assertTrue(detector.matches(input), "expected valid: $input")
    }

    @ParameterizedTest
    @ValueSource(
        strings = [
            "",
            "@b.c",
            "a@.c",
            "a@b.",
            "a@b@c.com",
            "a.b@b.b.c",
            "joseph ditton@usu.edu",
            "a b@c.d",
            "a@b c.d",
            "a@b.c d",
            "a@@b.c",
            "a@b..c",
            "abc",
            "a@bc"
        ]
    )
    fun `invalid emails`(input: String) {
        assertFalse(detector.matches(input), "expected invalid: '$input'")
    }

    @Test
    fun `part1 allows periods then at`() {
        assertTrue(EmailStartState.next("a") === EmailPart1State)
        assertTrue(EmailPart1State.next(".") === EmailPart1State)
        assertTrue(EmailPart1State.next("@") === EmailNeedPart2State)
        assertTrue(EmailStartState.next("@") === EmailDeadState)
        assertTrue(EmailStartState.next(" ") === EmailDeadState)
    }

    @Test
    fun `exactly one period after at`() {
        assertTrue(EmailNeedPart2State.next("b") === EmailPart2State)
        assertTrue(EmailPart2State.next(".") === EmailNeedPart3State)
        assertTrue(EmailNeedPart3State.next("c") === EmailPart3State)
        assertTrue(EmailPart3State.isAccepting())
        assertTrue(EmailPart3State.next(".") === EmailDeadState)
        assertTrue(EmailNeedPart2State.next(".") === EmailDeadState)
    }
}
