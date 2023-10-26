package com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.冒險者.繼承抽象類別

import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.冒險者.抽象類別.Adventurer

/**
 * 鬥士
 */
class Warrior: Adventurer() {

    override fun display() {  // 拿到Weapon、Clothes的抽象類別的方法
        println("我是鬥士，裝備:")
        weapon?.display()
        clothes?.display()
    }
}