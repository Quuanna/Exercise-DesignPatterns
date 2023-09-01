package com.example.designpatternsexercicse.creationalPatterns.singletonDemo

import com.example.designpatternsexercicse.creationalPatterns.Singleton
import com.example.designpatternsexercicse.creationalPatterns.SingletonGreed


class SingletonTest(private val id: String) : Thread() {

    /**
     * 多執行序造成的問題:
     *  執行序執行的時候就去呼叫Singleton.getInstance()，多執行幾次會出現兩個不同的Singleton
     */
    override fun run() {
        val singleton = Singleton().getInstance0()
        if (singleton != null) {
            // 用hashCode判斷前後兩次取到的Singleton物件是否為同一個
            println("$id = 產生 Singleton ${singleton.hashCode()}")
        }
    }
}

fun main() {
    /**
     * 1. 貪婪單例模式 Greed Singleton
     */
    println("1. 貪婪單例模式 Greed Singleton")
    val g1 = SingletonGreed.instance
    val g2 = SingletonGreed.instance
    val g3 = SingletonGreed.instance
    println("g1: ${g1.hashCode()}")
    println("g2: ${g2.hashCode()}")
    println("g3: ${g3.hashCode()}")
    println("================================")

    /**
     *  2. 單執行緒的時候，s1與s2確實為同一個物件
     *
     *  println:
     */
    println("2. 單執行緒的時候，s1與s2確實為同一個物件")
    val s1 = Singleton.getInstance()
    val s2 = Singleton.getInstance()
    println("s1: ${s1.hashCode()}")
    println("s2: ${s2.hashCode()}")
    println("================================")

    /**
     * 2-1 多執行緒下只建立同一個物件
     */
    println("2-1 多執行緒下只建立同一個物件")
    val syn1 = Singleton.getInstanceSyn()
    val syn2 = Singleton.getInstanceSyn()
    println("syn1: ${syn1.hashCode()}")
    println("syn2: ${syn2.hashCode()}")
    println("================================")

    println("2-2 多執行緒下只建立同一個物件")
    val syn11 = Singleton.getInstanceSyn2()
    val syn22 = Singleton.getInstanceSyn2()
    println("syn11: ${syn11.hashCode()}")
    println("syn22: ${syn22.hashCode()}")
    println("================================")

    /**
     *   2-3. 兩個執行緒同時執行，產生兩個物件
     *
     *   println:
     *      Theard1 = 產生 Singleton 932607259
     *      Theard2 = 產生 Singleton 1740000325
     */
    println("2-1. 兩個執行緒同時執行，產生兩個物件")
    val t1: Thread = SingletonTest("Theard1")
    val t2: Thread = SingletonTest("Theard2")
    t1.start() // run
    t2.start()


}
