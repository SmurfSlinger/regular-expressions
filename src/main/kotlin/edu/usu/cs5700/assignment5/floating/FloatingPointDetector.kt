package edu.usu.cs5700.assignment5.floating

import edu.usu.cs5700.assignment5.State
import edu.usu.cs5700.assignment5.StateMachineDetector

class FloatingPointDetector : StateMachineDetector() {
    override fun initialState(): State = FloatStartState
}
