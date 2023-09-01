package com.example.designpatternsexercicse.creationalPatterns.factoryType.simpleFactoryDemo

import com.example.designpatternsexercicse.creationalPatterns.factoryType.AdventurerType

/**
 * 冒險者類型介面
 */
interface Adventurer {
    fun getType(): AdventurerType
}

// 弓箭手
class Archer : Adventurer {
    override fun getType(): AdventurerType {
        println("我是弓箭手")
        return AdventurerType.ARCHER
    }
}

// 鬥士
class Warrior : Adventurer {
    override fun getType(): AdventurerType {
        println("我是鬥士")
        return AdventurerType.WARRIOR
    }
}

// 牧師
class Priest: Adventurer {
    override fun getType(): AdventurerType {
        println("我是牧師")
        return AdventurerType.PRIEST
    }
}



