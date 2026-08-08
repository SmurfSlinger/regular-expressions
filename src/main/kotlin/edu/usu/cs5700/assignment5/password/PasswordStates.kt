package edu.usu.cs5700.assignment5.password

import edu.usu.cs5700.assignment5.CharacterClasses
import edu.usu.cs5700.assignment5.State

object PasswordNoneState : State {
    override fun next(token: String): State = when {
        CharacterClasses.isUppercase(token) -> PasswordCapitalOnlyState
        CharacterClasses.isPasswordSpecial(token) -> PasswordSpecialLastState
        else -> PasswordNoneState
    }

    override fun isAccepting(): Boolean = false
}

object PasswordCapitalOnlyState : State {
    override fun next(token: String): State =
        if (CharacterClasses.isPasswordSpecial(token)) {
            PasswordBothLastSpecialState
        } else {
            PasswordCapitalOnlyState
        }

    override fun isAccepting(): Boolean = false
}

object PasswordSpecialLastState : State {
    override fun next(token: String): State = when {
        CharacterClasses.isUppercase(token) -> PasswordBothNotLastSpecialState
        CharacterClasses.isPasswordSpecial(token) -> PasswordSpecialLastState
        else -> PasswordSpecialNotLastState
    }

    override fun isAccepting(): Boolean = false
}

object PasswordSpecialNotLastState : State {
    override fun next(token: String): State = when {
        CharacterClasses.isUppercase(token) -> PasswordBothNotLastSpecialState
        CharacterClasses.isPasswordSpecial(token) -> PasswordSpecialLastState
        else -> PasswordSpecialNotLastState
    }

    override fun isAccepting(): Boolean = false
}

object PasswordBothLastSpecialState : State {
    override fun next(token: String): State =
        if (CharacterClasses.isPasswordSpecial(token)) {
            PasswordBothLastSpecialState
        } else {
            PasswordBothNotLastSpecialState
        }

    override fun isAccepting(): Boolean = false
}

object PasswordBothNotLastSpecialState : State {
    override fun next(token: String): State =
        if (CharacterClasses.isPasswordSpecial(token)) {
            PasswordBothLastSpecialState
        } else {
            PasswordBothNotLastSpecialState
        }

    override fun isAccepting(): Boolean = true
}
