package com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.冒險者.介面

import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.冒險者.抽象類別.Adventurer

/**
 *  工廠介面-冒險者訓練營(這只是一個概念或規範，要訓練什麼，怎麼訓練留給子類別實作)
 *
 *  訓練冒險者的過程，訓練後請給我一個冒險者
 */
interface TrainingCamp {
    fun trainAdventure(): Adventurer
}