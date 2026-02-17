fun main() {
    try {
        val trip = Trip()
        println("Введите номер поезда: ")
        trip.trainNumber = readln()
        println("Введите пункт назначения: ")
        trip.destination = readln()
        println("Введите дни следования: ")
        trip.days = readln()
        println("Введите время прибытия (ЧЧ:ММ): ")
        trip.arrivalTime = readln()
        println("Введите время стоянки (минуты): ")
        trip.stopTime = readln().toInt()
        println("\nИнформация о поездке")
        trip.printInfo()

        println("\nВремя прибытия (час): ${trip.getArrivalHour()}")
        println("Время прибытия (минуты): ${trip.getArrivalMinute()}")

        if (trip.isLongStop()) {
            println("Стоянка длительная (> 20 мин)")
        } else {
            println("Стоянка короткая")
        }
    } catch (e: NumberFormatException) {
        println("Ошибка: введите корректные числа")
    } catch (e: Exception) {
        println("Ошибка: ${e.message}")
    }
}