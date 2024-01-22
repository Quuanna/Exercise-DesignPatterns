package com.example.designpatternsexercicse

import com.example.designpatternsexercicse.c03.AbstractFactory.冒險者訓練營.WarriorTrainingCamp
import com.example.designpatternsexercicse.`1_creationalPatterns`.abstractFactory.ex範例戰鬥營裝備工廠.冒險者.介面.TrainingCamp
import com.example.designpatternsexercicse.`1_creationalPatterns`.abstractFactory.ex範例戰鬥營裝備工廠.冒險者.介面實作.ArcherTrainingCamp
import com.example.designpatternsexercicse.`1_creationalPatterns`.abstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.介面實做.ArcherEquipFactory
import com.example.designpatternsexercicse.`1_creationalPatterns`.abstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.介面實做.WarriorEquipFactory
import com.example.designpatternsexercicse.c03.AbstractFactory.練習3.介面.ProductAbstractFactory
import com.example.designpatternsexercicse.c03.AbstractFactory.練習3.介面實作.ConcreteFactory1
import org.junit.Assert
import org.junit.Test


class C03TestAbstractFactory {

    @Test
    fun equipFactoryTest() {
        println("==========抽像工廠模式測試==========")

        // 幫弓箭手產生裝備
        val equipFactory =
            ArcherEquipFactory()
        val archerClothes = equipFactory.productArmor() // 衣服
        val archerWeapon = equipFactory.productWeapon() // 裝備

        // 驗證裝備防禦力，武器的攻擊力、範圍
        Assert.assertEquals(5, archerClothes.def)
        Assert.assertEquals(10, archerWeapon.atk)
        Assert.assertEquals(10, archerWeapon.range)

        // 幫鬥士產生裝備
        val equipFactory2 =
            WarriorEquipFactory()
        val warriorClothes = equipFactory2.productArmor() // 衣服
        val warriorWeapon = equipFactory2.productWeapon() // 裝備

        // 驗證裝備防禦力，武器的攻擊力、範圍
        Assert.assertEquals(10, warriorClothes.def)
        Assert.assertEquals(10, warriorWeapon.atk)
        Assert.assertEquals(1, warriorWeapon.range)

        // ===================================================

        // 弓箭手訓練營
        val camp: TrainingCamp =
            ArcherTrainingCamp() // 取得訓練
        val archer = camp.trainAdventure() // 取得裝備
        archer.display() // 查看狀態

        // 鬥士訓練營
        val campWarrior: TrainingCamp = WarriorTrainingCamp()
        val warrior = campWarrior.trainAdventure()
        warrior.display()
    }

    @Test
    fun productAbstractFactoryTest() {
        println("==========抽像工廠模式測試==========")

        val concrete1: ProductAbstractFactory = ConcreteFactory1()
        val productA1 = concrete1.createProductA()
        println(productA1.name)
    }
}