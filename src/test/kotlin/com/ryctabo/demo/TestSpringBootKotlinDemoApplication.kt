package com.ryctabo.demo

import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
    fromApplication<SpringBootKotlinDemoApplication>().with(TestcontainersConfiguration::class).run(*args)
}
