package com.example.designpatternsexercicse.c01.simpleFactory.ex戰鬥訓練營

class ImplementationArcher : Adventurer {
    override fun getType(): EnumAdventurerType {
        println("我是弓箭手")
        return EnumAdventurerType.ARCHER
    }
}