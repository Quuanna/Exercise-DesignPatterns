package com.example.designpatternsexercicse

import com.example.designpatternsexercicse.`1_creationalPatterns`.simpleFactory.ex戰鬥訓練營.EnumAdventurerType
import com.example.designpatternsexercicse.`1_creationalPatterns`.simpleFactory.ex戰鬥訓練營.TrainingCampFactory
import com.example.designpatternsexercicse.`1_creationalPatterns`.simpleFactory.ex產品.ProductType
import com.example.designpatternsexercicse.`1_creationalPatterns`.simpleFactory.ex產品.SimpleFactory
import org.junit.Assert
import org.junit.Test

class C01TestSimpleFactory {

    @Test
    fun testAdventurer() {
        val memberA =  TrainingCampFactory.trainAdventurer(EnumAdventurerType.ARCHER)
        val memberB =  TrainingCampFactory.trainAdventurer(EnumAdventurerType.WARRIOR)

        //看看是不是真的訓練出我們想要的冒險者
        Assert.assertEquals(memberA.getType(), EnumAdventurerType.ARCHER)
        Assert.assertEquals(memberB.getType(), EnumAdventurerType.WARRIOR)
    }

    @Test
    fun testProduct() {
        val productA = SimpleFactory.product(ProductType.PRODUCT_A)
        val productB = SimpleFactory.product(ProductType.PRODUCT_B)

        Assert.assertEquals(productA.getType(), ProductType.PRODUCT_A)
        Assert.assertEquals(productB.getType(), ProductType.PRODUCT_B)
    }
}