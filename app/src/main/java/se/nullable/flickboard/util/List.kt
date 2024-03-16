package se.nullable.flickboard.util

inline fun <T> List<T>.replaceElement(i: Int, f: (T) -> T): List<T> =
    toMutableList().also { it[i] = f(it[i]) }