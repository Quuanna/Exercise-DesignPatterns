package com.example.designpatternsexercicse.a_creationalPatterns.a_singleton

/**
 * 貪婪單例模式 Greed Singleton
 * - 一開始就建立物件，在 build Time，這樣只要一直回傳這個物件就是簡單的singleton
 * - 缺點: 可能不需要在一開始就使用此資源，消耗很多資源
 */

object SingletonGreed {}


fun main() {
    /**
     * 1. 貪婪單例模式 Greed Singleton
     */
    println("1. 貪婪單例模式 Greed Singleton")
    val g1 = SingletonGreed
    val g2 = SingletonGreed
    val g3 = SingletonGreed
    println("g1: ${g1.hashCode()}")
    println("g2: ${g2.hashCode()}")
    println("g3: ${g3.hashCode()}")
    println("================================")
}