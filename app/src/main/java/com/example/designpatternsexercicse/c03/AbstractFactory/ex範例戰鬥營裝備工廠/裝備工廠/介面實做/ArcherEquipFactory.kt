package com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.介面實做

import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.介面.EquipFactory
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.抽象類別.Clothes
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.繼承抽象類別.Leather
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.抽象類別.Weapon
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.繼承抽象類別.Bow

/**
 * 專門生產弓箭手裝備的工廠(ConcreteFactory)
 */
class ArcherEquipFactory : EquipFactory {

    override fun productWeapon(): Weapon {
        val bow = Bow()
        bow.atk = 10
        bow.range = 10
        return bow
    }

    override fun productArmor(): Clothes {
        val leather = Leather()
        leather.def = 5
        return leather
    }
}