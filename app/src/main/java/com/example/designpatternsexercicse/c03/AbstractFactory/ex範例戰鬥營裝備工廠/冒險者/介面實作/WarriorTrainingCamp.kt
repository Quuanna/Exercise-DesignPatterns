package com.example.designpatternsexercicse.c03.AbstractFactory.冒險者訓練營

import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.冒險者.介面.TrainingCamp
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.冒險者.抽象類別.Adventurer
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.冒險者.繼承抽象類別.Warrior
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.介面.EquipFactory
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.介面實做.WarriorEquipFactory

/**
 * 實體工廠 - 鬥士訓練營
 */
class WarriorTrainingCamp : TrainingCamp {

    override fun trainAdventure(): Adventurer {
        println("訓練一個鬥士")
        println("...進行基本訓練")
        println("...弓箭手訓練課程")
        println("訓練完成配發裝備")

        val factory: EquipFactory = WarriorEquipFactory()
        val warrior = Warrior()
        warrior.weapon = factory.productWeapon()
        warrior.clothes = factory.productArmor()
        return warrior
    }
}