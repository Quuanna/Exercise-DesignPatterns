package com.example.designpatternsexercicse.c01.simpleFactory.ex戰鬥訓練營

// 牧師
class ImplementationPriest: Adventurer {
    override fun getType(): EnumAdventurerType {
        println("我是牧師")
        return EnumAdventurerType.PRIEST
    }
}
