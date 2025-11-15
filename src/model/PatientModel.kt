package model

data class PatientModel(
    var name: String = "",
    var queueAhead: Int = 0,
    var doctor: String = "",
    var waitingTime: Int = 0
)
