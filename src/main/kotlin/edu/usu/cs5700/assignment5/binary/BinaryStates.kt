package edu.usu.cs5700.assignment5.binary

import edu.usu.cs5700.assignment5.State

object BinaryStartState : State {
    override fun next(token: String): State =
        if (token == "1") BinaryLastOneState else BinaryDeadState

    override fun isAccepting(): Boolean = false
}

object BinaryLastOneState : State {
    override fun next(token: String): State = when (token) {
        "1" -> BinaryLastOneState
        "0" -> BinaryLastZeroState
        else -> BinaryDeadState
    }

    override fun isAccepting(): Boolean = true
}

object BinaryLastZeroState : State {
    override fun next(token: String): State = when (token) {
        "0" -> BinaryLastZeroState
        "1" -> BinaryLastOneState
        else -> BinaryDeadState
    }

    override fun isAccepting(): Boolean = false
}

object BinaryDeadState : State {
    override fun next(token: String): State = BinaryDeadState

    override fun isAccepting(): Boolean = false
}
