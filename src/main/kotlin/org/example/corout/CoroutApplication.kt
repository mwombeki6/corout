package org.example.corout

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import kotlinx.coroutines.*

@SpringBootApplication
class CoroutApplication

fun main(args: Array<String>) {
    //runApplication<CoroutApplication>(*args)
    runBlocking { // CoroutineScope
        //delay(1000L)
        //doWorld()
        //println("just have it now!")
        repeat(50_000) {
            launch {
                delay(10000)
                println(".erick mwombeki")
            }
        }
    }
}

suspend fun doWorld() = coroutineScope {
    launch {
        delay(4000)
        println("World War 1")
    }
    launch {
        delay(3000)
        println("World War 2")
    }
    println("Hello,")
}

suspend fun letit() = coroutineScope {
    launch {
        delay(5000)
        println("Let it pass through")
    }
    launch {
        delay(2000)
        println("living anonymous function")

    }
    launch {
        delay(2300)
        println("good evening night")
    }
    println("Let me lock in!")
}

//Suspending Function
//suspend fun doWorld() {
  //  delay(1000L)
    //println("World!")
//}
