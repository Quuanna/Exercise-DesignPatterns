package com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.冒險者.介面實作

import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.冒險者.介面.TrainingCamp
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.冒險者.抽象類別.Adventurer
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.冒險者.繼承抽象類別.Archer
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.介面.EquipFactory
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.介面實做.ArcherEquipFactory
/**
 * 實體工廠-弓箭手訓練營
 */
class ArcherTrainingCamp : TrainingCamp {
    override fun trainAdventure(): Adventurer {
        println("訓練一個弓箭手")
        println("...進行基本訓練")
        println("...弓箭手訓練課程")
        println("訓練完成配發裝備")

        val factory: EquipFactory = ArcherEquipFactory()
        val archer = Archer()
        archer.weapon = factory.productWeapon()
        archer.clothes = factory.productArmor()
        return archer
    }
}