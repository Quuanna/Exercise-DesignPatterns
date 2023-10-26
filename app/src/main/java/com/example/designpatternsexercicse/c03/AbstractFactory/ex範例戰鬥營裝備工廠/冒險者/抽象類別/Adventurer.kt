package com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.冒險者.抽象類別

import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.抽象類別.Clothes
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.抽象類別.Weapon

/**
 * 冒險者
 */
abstract class Adventurer {
    var weapon: Weapon? = null // 武器
    var clothes: Clothes? = null // 衣服

    /**
     * 看冒險者的狀態
     */
    abstract fun display()

}