package org.demo.kotlin.core.model

/** Kotlin replacement of the Java Genre from lectures 6-7. Display titles are Russian for the demo UI. */
enum class Genre(val title: String) {
    DRAMA("Драма"),
    CRIME("Криминал"),
    SCI_FI("Фантастика"),
    COMEDY("Комедия"),
    ANIMATION("Анимация"),
}
