package com.example.designpatternsexercicse

import com.example.designpatternsexercicse.c01.simpleFactory.ex戰鬥訓練營.EnumAdventurerType
import com.example.designpatternsexercicse.c02.factory.ex戰鬥營.TrainingCampArcher
import com.example.designpatternsexercicse.c02.factory.ex戰鬥營.TrainingCampPriest
import com.example.designpatternsexercicse.c02.factory.ex戰鬥營.TrainingCampWarrior
import com.example.designpatternsexercicse.c02.factory.ex戰鬥營.Adventurer
import org.junit.Assert
import org.junit.Test

class C02TestFactory {

    @Test
    fun test() {
        println("*******工廠模式測試*********")

        // 弓箭手營
        val trainingCampArcher = TrainingCampArcher()
        val memberA: Adventurer = trainingCampArcher.trainAdventure(EnumAdventurerType.ARCHER)
        Assert.assertEquals(memberA.getType(), EnumAdventurerType.ARCHER)

        // 鬥士營
        val trainingCampWarrior = TrainingCampWarrior()
        val memberB: Adventurer = trainingCampWarrior.trainAdventure(EnumAdventurerType.WARRIOR)
        Assert.assertEquals(memberB.getType(), EnumAdventurerType.WARRIOR)

        // 牧師
        val trainingCampPriest = TrainingCampPriest()
        val memberC: Adventurer = trainingCampPriest.trainAdventure(EnumAdventurerType.PRIEST)
        Assert.assertEquals(memberC.getType(), EnumAdventurerType.PRIEST)
    }
}