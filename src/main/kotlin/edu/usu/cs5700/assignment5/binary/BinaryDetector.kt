package edu.usu.cs5700.assignment5.binary

import edu.usu.cs5700.assignment5.State
import edu.usu.cs5700.assignment5.StateMachineDetector

class BinaryDetector : StateMachineDetector() {
    override fun initialState(): State = BinaryStartState
}
