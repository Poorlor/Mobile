fun main() {
    while (true) {
        println("\n===============================")
        println("Выберите задачу для решения:")
        println("1 — List: количество пар равных элементов")
        println("2 — Set: общие числа двух списков")
        println("3 — Map: самое редкое слово")
        println("0 — Выход из программы")
        println("===============================")
        print("Ваш выбор: ")

        when (readln().trim()) {
            "1" -> task1()
            "2" -> task2()
            "3" -> task3()
            "0" -> {
                println("Программа завершена.")
                break
            }
            else -> println("Ошибка: введите число от 0 до 3.")
        }
    }
}

fun task1() {
    println("\n--- Задача 1 ---")
    println("Введите список чисел через пробел:")
    val numbers: List<Int> = readNumbers()
    var count = 0L

    for (i in numbers.indices) {
        for (j in i + 1 until numbers.size) {
            if (numbers[i] == numbers[j]) {
                count++
            }
        }
    }
    println("Количество пар равных элементов: $count")
}

fun task2() {
    println("\n--- Задача 2 ---")
    println("Введите первый список чисел через пробел:")
    val numbers1: List<Int> = readNumbers()
    println("Введите второй список чисел через пробел:")
    val numbers2: List<Int> = readNumbers()

    val set1: Set<Int> = numbers1.toSet()
    val set2: Set<Int> = numbers2.toSet()
    val commonNumbers: MutableSet<Int> = mutableSetOf()

    for (num in set1) {
        if (num in set2) {
            commonNumbers.add(num)
        }
    }
    println("Общие числа: ${commonNumbers.sorted().joinToString(" ")}")
}

fun task3() {
    println("\n--- Задача 3 ---")
    println("Введите строку текста:")
    val text = readln().trim().lowercase()
    val words: List<String> = text.split("[\\s\\p{P}]+".toRegex())
    val wordCounts: MutableMap<String, Int> = mutableMapOf()

    for (word in words) {
        if (word.isNotEmpty()) {
            val count = wordCounts.getOrDefault(word, 0)
            wordCounts[word] = count + 1
        }
    }

    if (wordCounts.isEmpty()) {
        println("В строке нет слов.")
        return
    }

    var rareWord = ""
    var minCount = words.size + 1
    for (word in wordCounts.keys) {
        val count = wordCounts.getOrDefault(word, 0)
        if (count < minCount || (count == minCount && word < rareWord)) {
            minCount = count
            rareWord = word
        }
    }
    println("Самое редкое слово: $rareWord")
}

fun readNumbers(): List<Int> {
    val text = readln().trim()
    if (text.isEmpty()) {
        return listOf()
    }
    return text.split("\\s+".toRegex()).map { it.toInt() }
}
