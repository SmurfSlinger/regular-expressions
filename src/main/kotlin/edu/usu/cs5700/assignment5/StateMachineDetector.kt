package edu.usu.cs5700.assignment5

/**
 * Context for the State Pattern, with Template Method skeleton in [matches].
 *
 * Subclasses supply [initialState] and optionally [preValidate].
 * Character processing and acceptance are delegated to [State] objects.
 */
abstract class StateMachineDetector {

    protected abstract fun initialState(): State

    protected open fun preValidate(input: String): Boolean = true

    fun matches(input: String): Boolean {
        if (!preValidate(input)) {
            return false
        }

        var state = initialState()

        for (i in input.indices) {
            val token = input.substring(i, i + 1)
            state = state.next(token)
        }

        return state.isAccepting()
    }
}
