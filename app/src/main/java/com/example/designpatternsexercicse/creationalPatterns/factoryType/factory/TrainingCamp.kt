package com.example.designpatternsexercicse.creationalPatterns.factoryType.factory

import com.example.designpatternsexercicse.creationalPatterns.factoryType.AdventurerType

/**
 *  工廠介面-冒險者訓練營(這只是一個概念或規範，要訓練什麼，怎麼訓練留給子類別實作)
 */
interface TrainingCamp {
    // 訓練冒險者的過程，訓練後請給我一個冒險者
    fun trainAdventure(type: AdventurerType): Adventurer
}

class ArcherTrainingCamp: TrainingCamp {
    override fun trainAdventure(type: AdventurerType): Adventurer {
        println("訓練一個弓箭手")
        return Archer()
    }
}

class WarriorTrainingCamp: TrainingCamp {
    override fun trainAdventure(type: AdventurerType): Adventurer {
        println("訓練一個鬥士")
        return Warrior()
    }
}

class PriestTrainingCamp: TrainingCamp {
    override fun trainAdventure(type: AdventurerType): Adventurer {
        println("訓練一個牧師")
        return Priest()
    }
}

