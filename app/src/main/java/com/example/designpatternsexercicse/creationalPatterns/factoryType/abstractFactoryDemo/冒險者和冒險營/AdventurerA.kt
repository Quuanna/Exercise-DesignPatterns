package com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.冒險者和冒險營

import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass.Clothes
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass.Weapon


/**
 * 抽象冒險者，屬性裝備
 */
abstract class AdventurerA {
    var weapon: Weapon? = null // 武器
    var clothes: Clothes? = null // 衣服

    /**
     * 看冒險者狀態
     */
    open fun display() {
        println(" Weapon = $weapon / Clothes = $clothes")
    }
}


/**
 * 弓箭手
 */
class ArcherA : AdventurerA() {
    override fun display() {
        println("我是弓箭手，裝備:")
        weapon?.display()
        println()
        clothes?.display()
        println()
    }
}

/**
 * 鬥士
 */
class WarriorA : AdventurerA() {
    override fun display() {
        println("我是鬥士，裝備:")
        weapon?.display()
        println()
        clothes?.display()
        println()
    }
}