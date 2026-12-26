
package com.engdoctor.studix

data class Subject(
    val id: Long = System.currentTimeMillis(),
    val name: String,
    val color: Long = 0xFF7655FF
)
