package com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.抽象類別

/**
 * 抽象武器(Product)
 */
abstract class Weapon {
    var atk: Int? = null
    var range: Int? = null

    /**
     * 展示武器
     */
    fun display() {
        print(" 展示武器 = " + this.javaClass.simpleName + " atk:" + atk + " range:" + range)
    }
}
