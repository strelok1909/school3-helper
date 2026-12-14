package com.school3.helper.model

enum class Subject(val title: String) {
    MATH("Математика"),
    RUSSIAN("Русский язык")
}

data class FormulaRow(
    val label: String,
    val formula: String
)

data class StudyCard(
    val id: String,
    val subject: Subject,
    val category: String,
    val title: String,
    val summary: String,
    val formulas: List<FormulaRow> = emptyList(),
    val bulletPoints: List<String> = emptyList(),
    val example: String? = null,
    val tableHeaders: List<String> = emptyList(),
    val tableRows: List<List<String>> = emptyList()
)

data class DictionaryWord(
    val word: String,
    val hint: String
)
