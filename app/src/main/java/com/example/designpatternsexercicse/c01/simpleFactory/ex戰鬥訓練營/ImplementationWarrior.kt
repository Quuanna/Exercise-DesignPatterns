package com.example.designpatternsexercicse.c01.simpleFactory.ex戰鬥訓練營

class ImplementationWarrior: Adventurer {
    override fun getType(): EnumAdventurerType {
        println("我是鬥士")
        return EnumAdventurerType.WARRIOR
    }
}