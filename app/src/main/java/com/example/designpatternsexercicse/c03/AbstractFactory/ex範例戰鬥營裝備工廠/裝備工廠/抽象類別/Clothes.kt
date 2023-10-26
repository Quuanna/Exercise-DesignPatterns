package com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.抽象類別

/**
 * 抽象上衣 (Product)
 */
abstract class Clothes {
    var def: Int? = null // 防禦力

    /**
     * 展示武器
     */
    fun display() {
        println(" 展示上衣 = " + this.javaClass.simpleName +   " 防禦力 $def")
    }
}

