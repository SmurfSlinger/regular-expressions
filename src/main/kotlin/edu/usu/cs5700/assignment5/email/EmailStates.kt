package edu.usu.cs5700.assignment5.email

import edu.usu.cs5700.assignment5.CharacterClasses
import edu.usu.cs5700.assignment5.State

object EmailStartState : State {
    override fun next(token: String): State =
        if (CharacterClasses.isSpace(token) || token == "@") EmailDeadState else EmailPart1State

    override fun isAccepting(): Boolean = false
}

object EmailPart1State : State {
    override fun next(token: String): State = when {
        CharacterClasses.isSpace(token) -> EmailDeadState
        token == "@" -> EmailNeedPart2State
        else -> EmailPart1State
    }

    override fun isAccepting(): Boolean = false
}

object EmailNeedPart2State : State {
    override fun next(token: String): State =
        if (CharacterClasses.isSpace(token) || token == "@" || token == ".") {
            EmailDeadState
        } else {
            EmailPart2State
        }

    override fun isAccepting(): Boolean = false
}

object EmailPart2State : State {
    override fun next(token: String): State = when {
        CharacterClasses.isSpace(token) || token == "@" -> EmailDeadState
        token == "." -> EmailNeedPart3State
        else -> EmailPart2State
    }

    override fun isAccepting(): Boolean = false
}

object EmailNeedPart3State : State {
    override fun next(token: String): State =
        if (CharacterClasses.isSpace(token) || token == "@" || token == ".") {
            EmailDeadState
        } else {
            EmailPart3State
        }

    override fun isAccepting(): Boolean = false
}

object EmailPart3State : State {
    override fun next(token: String): State =
        if (CharacterClasses.isSpace(token) || token == "@" || token == ".") {
            EmailDeadState
        } else {
            EmailPart3State
        }

    override fun isAccepting(): Boolean = true
}

object EmailDeadState : State {
    override fun next(token: String): State = EmailDeadState

    override fun isAccepting(): Boolean = false
}
