import kotlin.random.Random

fun main() {
    val students = 20
    val exams = 3

    val group1 = Array(students) {
        IntArray(exams) { Random.nextInt(2, 6) }
    }
    val group2 = Array(students) {
        IntArray(exams) { Random.nextInt(2, 6) }
    }
    val group3 = Array(students) {
        IntArray(exams) { Random.nextInt(2, 6) }
    }

    var sum1 = 0
    var sum2 = 0
    var sum3 = 0

    for (i in 0 until students) {
        for (j in 0 until exams) {
            sum1 += group1[i][j]
            sum2 += group2[i][j]
            sum3 += group3[i][j]
        }
    }

    val average1 = sum1.toDouble() / (students * exams)
    val average2 = sum2.toDouble() / (students * exams)
    val average3 = sum3.toDouble() / (students * exams)

    println("Средняя оценка 1 группы: $average1")
    println("Средняя оценка 2 группы: $average2")
    println("Средняя оценка 3 группы: $average3")

    if (average1 >= average2 && average1 >= average3) {
        println("Лучшая группа: 1")
    }
    if (average2 >= average1 && average2 >= average3) {
        println("Лучшая группа: 2")
    }
    if (average3 >= average1 && average3 >= average2) {
        println("Лучшая группа: 3")
    }
}
