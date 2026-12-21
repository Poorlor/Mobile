fun sumOddNumbers(n: Int): Long {
    var count = 1L
    for (i in 1 until n) {
        count *= 5
    }

    var sum = 0L
    var place = 1L
    for (i in 0 until n) {
        sum += 25 * count * place
        place *= 10
    }
    return sum
}

fun countEvenDigits(number: Long): Int {
    var num = number
    var count = 0
    while (num > 0) {
        val digit = num % 10
        if (digit % 2 == 0L) {
            count++
        }
        num /= 10
    }
    return count
}

fun main() {
    println("Введите n:")
    val n = readln().toInt()

    if (n < 1 || n > 11) {
        println("Введите число от 1 до 11")
        return
    }

    val sum = sumOddNumbers(n)
    println("Сумма чисел: $sum")
    println("Количество четных цифр в сумме: ${countEvenDigits(sum)}")
}
