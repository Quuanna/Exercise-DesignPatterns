package com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.介面實做

import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.介面.EquipFactory
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.繼承抽象類別.Armor
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.抽象類別.Clothes
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.抽象類別.Weapon
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.繼承抽象類別.LongSword

/**
 * 專門生產鬥士裝備的工廠(ConcreteFactory)
 */
class WarriorEquipFactory : EquipFactory {

    override fun productWeapon(): Weapon {
        val longSword = LongSword()
        longSword.atk = 10
        longSword.range = 1
        return longSword
    }

    override fun productArmor(): Clothes {
        val clothesArmor = Armor()
        clothesArmor.def = 10
        return clothesArmor
    }
}