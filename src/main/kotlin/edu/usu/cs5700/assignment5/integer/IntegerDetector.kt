package edu.usu.cs5700.assignment5.integer

import edu.usu.cs5700.assignment5.State
import edu.usu.cs5700.assignment5.StateMachineDetector

class IntegerDetector : StateMachineDetector() {
    override fun initialState(): State = IntegerStartState
}
