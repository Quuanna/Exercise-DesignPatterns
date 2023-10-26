package com.example.designpatternsexercicse.c02.factory.ex戰鬥營

import com.example.designpatternsexercicse.c01.simpleFactory.ex戰鬥訓練營.EnumAdventurerType

/**
 *  工廠介面-冒險者訓練營(這只是一個概念或規範，要訓練什麼，怎麼訓練留給子類別實作)
 */
interface TrainingCamp {
    // 訓練冒險者的過程，訓練後請給我一個冒險者
    fun trainAdventure(type: EnumAdventurerType): Adventurer
}
