package com.example.designpatternsexercicse

import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.實體介面.ArcherEquipFactory
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.實體介面.WarriorEquipFactory
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.冒險者和冒險營.ArcherTrainingCamp
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.冒險者和冒險營.TrainingCampA
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.冒險者和冒險營.WarriorTrainingCamp
import org.junit.Assert
import org.junit.Test


class TrainingCampAbstractFactoryTest {
    @Test
    fun equipFactoryTest() {
        println("==========抽像工廠模式測試==========")

        // 幫弓箭手產生裝備
        val equipFactory = ArcherEquipFactory()
        val archerClothes = equipFactory.productArmor() // 衣服
        val archerWeapon = equipFactory.productWeapon() // 裝備

        // 驗證裝備防禦力，武器的攻擊力、範圍
        Assert.assertEquals(5, archerClothes.def)
        Assert.assertEquals(10 , archerWeapon.atk)
        Assert.assertEquals(10 , archerWeapon.range)

        // 幫鬥士產生裝備
        val equipFactory2 = WarriorEquipFactory()
        val warriorClothes = equipFactory2.productArmor() // 衣服
        val warriorWeapon = equipFactory2.productWeapon() // 裝備

        // 驗證裝備防禦力，武器的攻擊力、範圍
        Assert.assertEquals(10, warriorClothes.def)
        Assert.assertEquals(10, warriorWeapon.atk)
        Assert.assertEquals(1, warriorWeapon.range)

        // 弓箭手訓練營
        val camp: TrainingCampA = ArcherTrainingCamp()
        val archer = camp.trainAdventure()
        archer.display() // 查看狀態

        // 鬥士訓練營
        val campWarrior: TrainingCampA = WarriorTrainingCamp()
        val warrior = campWarrior.trainAdventure()
        warrior.display()
    }
}