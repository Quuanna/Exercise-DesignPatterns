package com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass

/**
 * 抽象上衣 (Product)
 */
abstract class Clothes {
    var def: Int? = null // 防禦力

    /**
     * 展示武器
     */
    fun display() {
        println(" def = $def")
    }
}


/**
 * 盔甲(ConcreteProduct)-鬥士上衣
 */
class Armor : Clothes()

// 新增更多的不同實作上衣類型


/**
 * 皮甲(ConcreteProduct)-弓箭手上衣
 */
class Leather : Clothes()
