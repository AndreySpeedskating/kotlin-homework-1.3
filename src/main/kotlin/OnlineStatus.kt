fun main() {
    // Тестирование функции calculateCommission
    println(agoToText(30))    // только что
    println(agoToText(120))   // 2 минуты назад
    println(agoToText(3600))  // 1 час назад
    println(agoToText(7200))  // 2 часа назад
    println(agoToText(86400)) // вчера
    println(agoToText(172800)) // позавчера
    println(agoToText(259200)) // давно
}

fun agoToText(secondsAgo: Int): String {
    return when {
        secondsAgo <= 60 -> "был(а) только что"
        secondsAgo <= 60 * 60 -> "был(а) ${getMinutesText(secondsAgo / 60)} назад"
        secondsAgo <= 24 * 60 * 60 -> "был(а) ${getHoursText(secondsAgo / 3600)} назад"
        secondsAgo <= 2 * 24 * 60 * 60 -> "был(а) вчера"
        secondsAgo <= 3 * 24 * 60 * 60 -> "был(а) позавчера"
        else -> "был(а) давно"
    }
}

fun getMinutesText(minutes: Int): String {
    return when {
        minutes % 10 == 1 && minutes % 100 != 11 -> "$minutes минуту"
        minutes % 10 in 2..4 && minutes % 100 !in 12..14 -> "$minutes минуты"
        else -> "$minutes минут"
    }
}

fun getHoursText(hours: Int): String {
    return when {
        hours == 1 || hours == 21 -> "$hours час"
        hours in 2..4 || hours in 22..24 -> "$hours часа"
        else -> "$hours часов"
    }
}