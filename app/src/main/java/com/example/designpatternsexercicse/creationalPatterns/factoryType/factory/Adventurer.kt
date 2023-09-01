package com.example.designpatternsexercicse.creationalPatterns.factoryType.factory

import com.example.designpatternsexercicse.creationalPatterns.factoryType.AdventurerType

/**
 * 冒險者介面
 */
interface Adventurer {
    fun getType(): AdventurerType
}

class Archer: Adventurer {
    override fun getType(): AdventurerType {
        println("我是弓箭手")
        return AdventurerType.ARCHER
    }
}

class Warrior: Adventurer {
    override fun getType(): AdventurerType {
        println("我是鬥士")
        return AdventurerType.WARRIOR
    }
}

// 新增
class Priest: Adventurer {
    override fun getType(): AdventurerType {
        println("我是牧師")
        return AdventurerType.PRIEST
    }
}