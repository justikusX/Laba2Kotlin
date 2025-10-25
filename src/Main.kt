fun main() {
    println("Введите число:")
    val number = readLine()?.toIntOrNull() ?: 123

    val steps = countStepsToZero(number)
    println("Для числа $number потребуется $steps действий")


    println("\nПроцесс вычитания:")
    demonstrateProcess(number)
}

fun countStepsToZero(number: Int): Int {
    var current = number
    var steps = 0

    while (current > 0) {
        val digitSum = getDigitSum(current)
        current -= digitSum
        steps++
    }

    return steps
}

fun getDigitSum(n: Int): Int {
    var num = n
    var sum = 0

    while (num > 0) {
        sum += num % 10
        num /= 10
    }

    return sum
}


fun demonstrateProcess(number: Int) {
    var current = number
    var step = 1

    while (current > 0) {
        val digitSum = getDigitSum(current)
        val next = current - digitSum
        println("Шаг $step: $current - $digitSum = $next")
        current = next
        step++
    }
    println("Достигнут 0!")
}