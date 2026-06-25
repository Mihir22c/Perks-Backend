package com.perks

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class PerksApplication

fun main(args: Array<String>) {
    runApplication<PerksApplication>(*args)
}
