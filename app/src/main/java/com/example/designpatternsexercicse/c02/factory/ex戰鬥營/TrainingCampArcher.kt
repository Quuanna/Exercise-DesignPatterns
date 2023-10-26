package com.example.designpatternsexercicse.c02.factory.ex戰鬥營

import com.example.designpatternsexercicse.c01.simpleFactory.ex戰鬥訓練營.EnumAdventurerType

class TrainingCampArcher : TrainingCamp {
    override fun trainAdventure(type: EnumAdventurerType): Adventurer {
        println("訓練一個弓箭手")
        return ImplementArcher()
    }
}