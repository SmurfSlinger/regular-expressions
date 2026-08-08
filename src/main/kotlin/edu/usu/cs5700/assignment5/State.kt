package edu.usu.cs5700.assignment5

/**
 * State role in the State Pattern.
 * Each concrete state processes one character represented as a one-character String.
 */
interface State {
    fun next(token: String): State
    fun isAccepting(): Boolean
}
