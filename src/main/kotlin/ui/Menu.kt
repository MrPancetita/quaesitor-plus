package org.example.ui

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

private val fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")

fun printBanner() {
    println()
    println("  ╔═══════════════════════════════════╗")
    println("  ║      QUAESITOR — Ilici Domus      ║")
    println("  ║  Búsqueda inteligente de pisos    ║")
    println("  ╚═══════════════════════════════════╝")
    println("  ${LocalDateTime.now().format(fmt)}")
    println()
}

