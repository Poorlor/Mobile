open class Date(val day: Int, val month: Int, val year: Int) {
    constructor() : this(1, 1, 2000)

    private fun daysInMonth(month: Int, year: Int): Int {
        return when (month) {
            2 -> if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) 29 else 28
            4, 6, 9, 11 -> 30
            else -> 31
        }
    }

    fun increaseYear(): Date {
        val newYear = year + 1
        var newDay = day
        if (newDay > daysInMonth(month, newYear)) {
            newDay = daysInMonth(month, newYear)
        }
        return Date(newDay, month, newYear)
    }

    fun decreaseDate(): Date {
        var newDay = day - 2
        var newMonth = month
        var newYear = year

        if (newDay <= 0) {
            newMonth--
            if (newMonth == 0) {
                newMonth = 12
                newYear--
            }
            newDay += daysInMonth(newMonth, newYear)
        }
        return Date(newDay, newMonth, newYear)
    }

    open fun getInfo(): String {
        return "$day.$month.$year"
    }

    fun destroy() {
        println("Объект ${getInfo()} уничтожен")
    }
}

fun printDateResults(date: Date) {
    println("Дата: ${date.getInfo()}")
    println("Дата после увеличения года: ${date.increaseYear().getInfo()}")
    println("Дата после уменьшения на 2 дня: ${date.decreaseDate().getInfo()}")
}

fun main() {
    println("Объект с конструктором по умолчанию:")
    val date1 = Date()
    printDateResults(date1)

    println("\nОбъект со значениями-константами:")
    val date2 = Date(1, 3, 2024)
    printDateResults(date2)

    println("\nВведите день:")
    val day = readln().toInt()
    println("Введите месяц:")
    val month = readln().toInt()
    println("Введите год:")
    val year = readln().toInt()

    val date3 = Date(day, month, year)
    printDateResults(date3)

    date1.destroy()
    date2.destroy()
    date3.destroy()
}
