fun main() {
    // Тестирование функции calculateCommission
    println("Комиссия: ${calculateCommission("Visa", 0, 5000)} руб.") // 38 руб.
    println("Комиссия: ${calculateCommission("Mastercard", 0, 10000)} руб.") // 0 руб.
    println("Комиссия: ${calculateCommission("Mastercard", 75000, 10000)} руб.") // 80 руб.
    println("Комиссия: ${calculateCommission("Мир", 0, 10000)} руб.") // 0 руб.
    println("Комиссия: ${calculateCommission("Visa", 0, 100)} руб.") // 35 руб. (мин. комиссия)

    // Тестирование лимитов
    println("Комиссия: ${calculateCommission("Visa", 0, 160000)} руб.") // -1 (превышен суточный лимит)
    println("Комиссия: ${calculateCommission("Visa", 500000, 110000)} руб.") // -1 (превышен месячный лимит)
}

fun calculateCommission(
    cardType: String = "Мир",
    previousTransfers: Int = 0,
    transferAmount: Int
): Int {
    // Проверка лимитов
    if (transferAmount > 150000) {
        println("Превышен суточный лимит перевода (150,000 руб.)")
        return -1
    }

    if (previousTransfers + transferAmount > 600000) {
        println("Превышен месячный лимит перевода (600,000 руб.)")
        return -1
    }

    return when (cardType) {
        "Mastercard" -> calculateMastercardCommission(previousTransfers, transferAmount)
        "Visa" -> calculateVisaCommission(transferAmount)
        "Мир" -> 0
        else -> {
            println("Неизвестный тип карты: $cardType")
            -1
        }
    }
}

fun calculateMastercardCommission(previousTransfers: Int, transferAmount: Int): Int {
    val freeLimit = 75000
    val amountAboveLimit = (previousTransfers + transferAmount - freeLimit).coerceAtLeast(0)

    return if (amountAboveLimit > 0) {
        (amountAboveLimit * 0.006 + 20).toInt()
    } else {
        0
    }
}

fun calculateVisaCommission(transferAmount: Int): Int {
    val commission = (transferAmount * 0.0075).toInt()
    return if (commission < 35) 35 else commission
}