class Employee(day: Int, month: Int, year: Int, val fullName: String) : Date(day, month, year) {
    override fun getInfo(): String {
        return "ФИО: $fullName, дата поступления: ${super.getInfo()}"
    }

    fun calculateYears(currentDay: Int, currentMonth: Int, currentYear: Int): Int {
        var years = currentYear - year
        if (currentMonth < month || (currentMonth == month && currentDay < day)) {
            years--
        }
        return years
    }
}

fun main() {
    println("Создание объекта класса-родителя")
    println("Введите день:")
    val day1 = readln().toInt()
    println("Введите месяц:")
    val month1 = readln().toInt()
    println("Введите год:")
    val year1 = readln().toInt()

    val parentObj = Date(day1, month1, year1)
    printDateResults(parentObj)

    println("\nСоздание объекта класса-потомка")
    println("Введите ФИО работника:")
    val fullName = readln()
    println("Введите день поступления:")
    val day2 = readln().toInt()
    println("Введите месяц поступления:")
    val month2 = readln().toInt()
    println("Введите год поступления:")
    val year2 = readln().toInt()

    val childObj = Employee(day2, month2, year2, fullName)

    println("Введите текущий день:")
    val currentDay = readln().toInt()
    println("Введите текущий месяц:")
    val currentMonth = readln().toInt()
    println("Введите текущий год:")
    val currentYear = readln().toInt()

    println(childObj.getInfo())
    println("Количество лет работы: ${childObj.calculateYears(currentDay, currentMonth, currentYear)}")
}
