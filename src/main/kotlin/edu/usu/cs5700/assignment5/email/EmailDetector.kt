package edu.usu.cs5700.assignment5.email

import edu.usu.cs5700.assignment5.State
import edu.usu.cs5700.assignment5.StateMachineDetector

class EmailDetector : StateMachineDetector() {
    override fun initialState(): State = EmailStartState
}
