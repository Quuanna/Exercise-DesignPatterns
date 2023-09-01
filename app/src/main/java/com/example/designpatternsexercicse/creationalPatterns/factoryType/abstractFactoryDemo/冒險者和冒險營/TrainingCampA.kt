package com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.冒險者和冒險營

import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.實體介面.ArcherEquipFactory
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.抽象介面.EquipFactory

interface TrainingCampA {

    // 訓練冒險者的過程，訓練後請給我一個冒險者
    fun trainAdventure(): AdventurerA
}


class ArcherTrainingCamp : TrainingCampA {
    private val factory: EquipFactory = ArcherEquipFactory()

    override fun trainAdventure(): AdventurerA {
        println("訓練一個弓箭手")
        // ...進行基本訓練
        // ...弓箭手訓練課程
        // 訓練完成配發裝備
        val archer = ArcherA()
        archer.weapon = factory.productWeapon()
        archer.clothes = factory.productArmor()
        return archer
    }
}

class WarriorTrainingCamp : TrainingCampA {
    private val factory: EquipFactory = ArcherEquipFactory()

    override fun trainAdventure(): AdventurerA {
        println("訓練一個鬥士")
        // ...進行基本訓練
        // ...弓箭手訓練課程
        // 訓練完成配發裝備
        val warrior = WarriorA()
        warrior.weapon = factory.productWeapon()
        warrior.clothes = factory.productArmor()
        return warrior
    }
}
