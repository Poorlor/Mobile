open class MobileOperator(
    val name: String,
    val costPerMinute: Double,
    val coverageArea: Double
) {
    open fun getQuality(): Double {
        return 100 * coverageArea / costPerMinute
    }

    open fun printInfo() {
        println("Название оператора: $name")
        println("Стоимость 1 минуты разговора: $costPerMinute")
        println("Площадь покрытия: $coverageArea")
        println("Качество объекта (Q): ${"%.3f".format(getQuality())}")
    }
}

class MobileOperatorWithFee(
    name: String,
    costPerMinute: Double,
    coverageArea: Double,
    val hasConnectionFee: Boolean
) : MobileOperator(name, costPerMinute, coverageArea) {
    override fun getQuality(): Double {
        if (hasConnectionFee) {
            return 0.7 * super.getQuality()
        }
        return 1.5 * super.getQuality()
    }

    override fun printInfo() {
        println("Название оператора: $name")
        println("Стоимость 1 минуты разговора: $costPerMinute")
        println("Площадь покрытия: $coverageArea")
        println("Наличие платы за каждое соединение (P): $hasConnectionFee")
        println("Качество объекта (Qp): ${"%.3f".format(getQuality())}")
    }
}

fun main() {
    println("Введите название оператора:")
    val name1 = readln()
    println("Введите стоимость 1 минуты разговора:")
    val cost1 = readln().toDouble()
    println("Введите площадь покрытия:")
    val area1 = readln().toDouble()

    if (cost1 <= 0.0) {
        println("Стоимость минуты должна быть больше нуля")
        return
    }

    val operator1 = MobileOperator(name1, cost1, area1)
    operator1.printInfo()

    println("\nСоздание объекта класса 2-го уровня")
    println("Введите название оператора:")
    val name2 = readln()
    println("Введите стоимость 1 минуты разговора:")
    val cost2 = readln().toDouble()
    println("Введите площадь покрытия:")
    val area2 = readln().toDouble()
    println("Есть плата за каждое соединение? (1 - да, 0 - нет):")
    val hasFee = readln().toInt() == 1

    if (cost2 <= 0.0) {
        println("Стоимость минуты должна быть больше нуля")
        return
    }

    val operator2 = MobileOperatorWithFee(name2, cost2, area2, hasFee)
    operator2.printInfo()
}
