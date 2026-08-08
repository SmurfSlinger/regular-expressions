package edu.usu.cs5700.assignment5.floating

import edu.usu.cs5700.assignment5.CharacterClasses
import edu.usu.cs5700.assignment5.State

object FloatStartState : State {
    override fun next(token: String): State = when {
        token == "." -> FloatNeedFractionDigitState
        token == "0" -> FloatLeadingZeroState
        CharacterClasses.isNonZeroDigit(token) -> FloatIntegerDigitsState
        else -> FloatDeadState
    }

    override fun isAccepting(): Boolean = false
}

object FloatLeadingZeroState : State {
    override fun next(token: String): State =
        if (token == ".") FloatNeedFractionDigitState else FloatDeadState

    override fun isAccepting(): Boolean = false
}

object FloatIntegerDigitsState : State {
    override fun next(token: String): State = when {
        CharacterClasses.isDigit(token) -> FloatIntegerDigitsState
        token == "." -> FloatNeedFractionDigitState
        else -> FloatDeadState
    }

    override fun isAccepting(): Boolean = false
}

object FloatNeedFractionDigitState : State {
    override fun next(token: String): State =
        if (CharacterClasses.isDigit(token)) FloatFractionDigitsState else FloatDeadState

    override fun isAccepting(): Boolean = false
}

object FloatFractionDigitsState : State {
    override fun next(token: String): State =
        if (CharacterClasses.isDigit(token)) FloatFractionDigitsState else FloatDeadState

    override fun isAccepting(): Boolean = true
}

object FloatDeadState : State {
    override fun next(token: String): State = FloatDeadState

    override fun isAccepting(): Boolean = false
}
