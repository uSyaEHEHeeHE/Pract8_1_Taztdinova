class Trip {
    var trainNumber: String = ""
    var destination: String = ""
    var days: String = ""
    var arrivalTime: String = ""
    var stopTime: Int = 0  // время стоянки в минутах
    constructor()
    constructor(trainNumber: String, destination: String, days: String, arrivalTime: String, stopTime: Int) {
        this.trainNumber = trainNumber
        this.destination = destination
        this.days = days
        this.arrivalTime = arrivalTime
        this.stopTime = stopTime
    }
    fun printInfo() {
        println("Поезд №$trainNumber")
        println("Назначение: $destination")
        println("Дни следования: $days")
        println("Время прибытия: $arrivalTime")
        println("Время стоянки: $stopTime мин")
    }
    fun isLongStop(): Boolean {
        return stopTime > 20
    }
    fun getArrivalHour(): Int {
        return arrivalTime.split(":")[0].toInt()
    }
    fun getArrivalMinute(): Int {
        return arrivalTime.split(":")[1].toInt()
    }
}