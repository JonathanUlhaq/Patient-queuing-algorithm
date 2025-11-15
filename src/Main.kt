import model.DoctorModel
import model.PatientModel
import kotlin.system.exitProcess

fun main() {
    println("==Queue System Simulation==")

    println("Please input available doctor")
    val doctorCount = readln().toIntOrNull()

    println("Please input sum of patient")
    val sumPatient = readln().toIntOrNull()

    println("Please input average doctor consultation time in minute")
    println("Split with blank space, e.g. 1 2 3")
    val averageConsultationTime = readln().trim().split(" ")

    if (doctorCount == null || sumPatient == null) {
        println("Data not valid")
        exitProcess(400)
    }

    if (averageConsultationTime.size < doctorCount) {
        println("Average doctor consultation time not valid")
        exitProcess(400)
    }

    val listPatient = List(sumPatient) { index ->
        PatientModel(
            name = "Patient ${index + 1}",
        )
    }

    val listDoctor = List(doctorCount) { index ->
        DoctorModel(
            name = "Doctor ${index + 1}",
            averageConsultation = averageConsultationTime[index].toIntOrNull()
        )
    }

    println("== Calculation Result ==")
    val queueCalculation = calculateWaitingList(listDoctor, listPatient)
    queueCalculation.forEach { model ->
        println("${model.name} | ${model.doctor} | Waiting Time ${model.waitingTime} minute | Ahead ${model.queueAhead}")
    }

}

private fun calculateWaitingList(
    doctors: List<DoctorModel>,
    patient: List<PatientModel>
): List<PatientModel> {
    val doctorQueueCount = IntArray(doctors.size)
    patient.forEach { patientModel ->
        val indexAvailableDoctor: Int = doctors.indices.minBy { index -> doctors[index].availableTime }
        val currentDoctor: DoctorModel = doctors[indexAvailableDoctor]

        if (currentDoctor.averageConsultation == null) {
            println("Data not valid")
            exitProcess(500)
        }
        patientModel.waitingTime = currentDoctor.availableTime
        patientModel.queueAhead = doctorQueueCount[indexAvailableDoctor]
        patientModel.doctor = currentDoctor.name

        doctorQueueCount[indexAvailableDoctor]++
        currentDoctor.availableTime += currentDoctor.averageConsultation!!
    }

    return patient
}