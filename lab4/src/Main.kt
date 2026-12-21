class FixedBuffer<T>(private val capacity: Int) {
    private val elements = mutableListOf<T>()

    fun add(item: T): Boolean {
        if (isFull()) {
            return false
        }
        elements.add(item)
        return true
    }

    fun get(index: Int): T? {
        if (index < 0 || index >= elements.size) {
            return null
        }
        return elements[index]
    }

    fun isFull(): Boolean {
        return elements.size >= capacity
    }

    fun freeSpace(): Int {
        return capacity - elements.size
    }
}

fun main() {
    val buffer = FixedBuffer<Int>(3)

    println("Добавление 10: ${buffer.add(10)}")
    println("Добавление 20: ${buffer.add(20)}")
    println("Свободных мест: ${buffer.freeSpace()}")
    println("Буфер заполнен: ${buffer.isFull()}")

    println("Добавление 30: ${buffer.add(30)}")
    println("Добавление 40: ${buffer.add(40)}")

    println("Элемент с индексом 1: ${buffer.get(1)}")
    println("Элемент с индексом 3: ${buffer.get(3)}")
    println("Буфер заполнен: ${buffer.isFull()}")
    println("Свободных мест: ${buffer.freeSpace()}")
}
