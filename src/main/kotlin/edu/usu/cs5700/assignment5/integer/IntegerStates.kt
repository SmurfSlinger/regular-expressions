package edu.usu.cs5700.assignment5.integer

import edu.usu.cs5700.assignment5.CharacterClasses
import edu.usu.cs5700.assignment5.State

object IntegerStartState : State {
    override fun next(token: String): State =
        if (CharacterClasses.isNonZeroDigit(token)) IntegerDigitsState else IntegerDeadState

    override fun isAccepting(): Boolean = false
}

object IntegerDigitsState : State {
    override fun next(token: String): State =
        if (CharacterClasses.isDigit(token)) IntegerDigitsState else IntegerDeadState

    override fun isAccepting(): Boolean = true
}

object IntegerDeadState : State {
    override fun next(token: String): State = IntegerDeadState

    override fun isAccepting(): Boolean = false
}
