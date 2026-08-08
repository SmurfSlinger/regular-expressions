package edu.usu.cs5700.assignment5

/**
 * Token classifiers operating on one-character Strings.
 * No regex and no Char conversion.
 */
object CharacterClasses {

    private val DIGITS = setOf("0", "1", "2", "3", "4", "5", "6", "7", "8", "9")

    private val NON_ZERO_DIGITS = setOf("1", "2", "3", "4", "5", "6", "7", "8", "9")

    private val UPPERCASE = setOf(
        "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M",
        "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"
    )

    private val PASSWORD_SPECIALS = setOf("!", "@", "#", "$", "%", "&", "*")

    fun isDigit(token: String): Boolean = token in DIGITS

    fun isNonZeroDigit(token: String): Boolean = token in NON_ZERO_DIGITS

    fun isUppercase(token: String): Boolean = token in UPPERCASE

    fun isPasswordSpecial(token: String): Boolean = token in PASSWORD_SPECIALS

    fun isSpace(token: String): Boolean = token == " "
}
