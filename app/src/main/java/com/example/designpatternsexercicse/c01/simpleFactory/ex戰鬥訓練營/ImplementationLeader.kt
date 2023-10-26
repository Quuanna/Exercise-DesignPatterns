package com.example.designpatternsexercicse.c01.simpleFactory.ex戰鬥訓練營

class ImplementationLeader: Adventurer {
    override fun getType(): EnumAdventurerType {
        println("領隊")
        return EnumAdventurerType.LEADER
    }
}