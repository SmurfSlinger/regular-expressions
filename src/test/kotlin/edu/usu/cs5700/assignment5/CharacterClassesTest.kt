package edu.usu.cs5700.assignment5

import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class CharacterClassesTest {

    @Test
    fun digits() {
        assertTrue(CharacterClasses.isDigit("0"))
        assertTrue(CharacterClasses.isDigit("9"))
        assertFalse(CharacterClasses.isDigit("a"))
        assertFalse(CharacterClasses.isNonZeroDigit("0"))
        assertTrue(CharacterClasses.isNonZeroDigit("1"))
    }

    @Test
    fun uppercaseAndSpecials() {
        assertTrue(CharacterClasses.isUppercase("A"))
        assertTrue(CharacterClasses.isUppercase("Z"))
        assertFalse(CharacterClasses.isUppercase("a"))
        assertTrue(CharacterClasses.isPasswordSpecial("!"))
        assertTrue(CharacterClasses.isPasswordSpecial("*"))
        assertFalse(CharacterClasses.isPasswordSpecial("^"))
        assertTrue(CharacterClasses.isSpace(" "))
        assertFalse(CharacterClasses.isSpace("\t"))
    }
}
