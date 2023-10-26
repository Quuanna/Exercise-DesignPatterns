package com.example.designpatternsexercicse.c02.factory.ex戰鬥營

import com.example.designpatternsexercicse.c01.simpleFactory.ex戰鬥訓練營.EnumAdventurerType

/**
 * 冒險者介面 - 告訴別人你是哪種冒險者
 */
interface Adventurer {
    fun getType(): EnumAdventurerType
}