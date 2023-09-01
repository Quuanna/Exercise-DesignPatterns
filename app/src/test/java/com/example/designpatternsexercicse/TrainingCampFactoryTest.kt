package com.example.designpatternsexercicse

import com.example.designpatternsexercicse.creationalPatterns.factoryType.AdventurerType
import com.example.designpatternsexercicse.creationalPatterns.factoryType.factory.*
import org.junit.Assert
import org.junit.Test

class TrainingCampFactoryTest {

    @Test
    fun test() {
        println("*******工廠模式測試*********")

        // 弓箭手營
        val trainingCamp = ArcherTrainingCamp()
        val memberA: Adventurer = trainingCamp.trainAdventure(AdventurerType.ARCHER)
        Assert.assertEquals(memberA.getType(), AdventurerType.ARCHER)

        // 鬥士營
        val trainingCamp2 = WarriorTrainingCamp()
        val memberB: Adventurer = trainingCamp2.trainAdventure(AdventurerType.WARRIOR)
        Assert.assertEquals(memberB.getType(), AdventurerType.WARRIOR)

        // 牧師
        val trainingCamp3 = PriestTrainingCamp()
        val memberC: Adventurer = trainingCamp3.trainAdventure(AdventurerType.PRIEST)
        Assert.assertEquals(memberC.getType(), AdventurerType.PRIEST)
    }
}