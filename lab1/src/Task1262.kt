import kotlin.random.Random

fun main() {
    val rows = 3
    val cols = 4
    val array = Array(rows) {
        IntArray(cols) { Random.nextInt(1, 11) }
    }

    println("Исходный массив:")
    for (i in 0 until rows) {
        println(array[i].joinToString(", "))
    }

    val rowSums = IntArray(rows)
    val colSums = IntArray(cols)

    for (i in 0 until rows) {
        for (j in 0 until cols) {
            rowSums[i] += array[i][j]
            colSums[j] += array[i][j]
        }
    }

    println()
    println("Суммы строк: ${rowSums.joinToString(", ")}")
    println("Суммы столбцов: ${colSums.joinToString(", ")}")

    println()
    println("Суммы строк:")
    for (i in 0 until rows) {
        var sum = 0
        for (j in 0 until cols) {
            sum += array[i][j]
        }
        println(sum)
    }

    println("Суммы столбцов:")
    for (j in 0 until cols) {
        var sum = 0
        for (i in 0 until rows) {
            sum += array[i][j]
        }
        println(sum)
    }
}
