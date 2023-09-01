package com.example.designpatternsexercicse

import com.example.designpatternsexercicse.creationalPatterns.factoryType.AdventurerType
import com.example.designpatternsexercicse.creationalPatterns.factoryType.simpleFactoryDemo.TrainingCampFactory
import org.junit.Assert
import org.junit.Test

class TrainingCampSimpleFactoryTest {

    @Test
    fun test() {
        val memberA =  TrainingCampFactory.trainAdventurer(AdventurerType.ARCHER)
        val memberB =  TrainingCampFactory.trainAdventurer(AdventurerType.WARRIOR)

        //看看是不是真的訓練出我們想要的冒險者
        Assert.assertEquals(memberA.getType(), AdventurerType.ARCHER)
        Assert.assertEquals(memberB.getType(), AdventurerType.WARRIOR)
    }
}