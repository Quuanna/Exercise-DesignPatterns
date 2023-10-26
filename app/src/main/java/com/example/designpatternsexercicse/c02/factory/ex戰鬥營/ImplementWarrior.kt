package com.example.designpatternsexercicse.c02.factory.ex戰鬥營

import com.example.designpatternsexercicse.c01.simpleFactory.ex戰鬥訓練營.EnumAdventurerType

class ImplementWarrior : Adventurer {
    override fun getType(): EnumAdventurerType {
        println("我是鬥士")
        return EnumAdventurerType.WARRIOR
    }
}