package edu.usu.cs5700.assignment5.password

import edu.usu.cs5700.assignment5.State
import edu.usu.cs5700.assignment5.StateMachineDetector

class PasswordDetector : StateMachineDetector() {

    override fun initialState(): State = PasswordNoneState

    /**
     * Length is checked here, not counted by the state machine
     * (per assignment instructions).
     */
    override fun preValidate(input: String): Boolean = input.length >= 8
}
