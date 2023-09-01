package com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass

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
        print("  " + this.javaClass.simpleName + " atk:" + atk + " range:" + range)
    }
}


/**
 * 弓(ConcreteProduct)-弓箭手武器
 */
class Bow : Weapon()


/**
 * 長劍(ConcreteProduct)-鬥士武器
 */
class LongSword : Weapon()

