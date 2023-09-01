package com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.實體介面

import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass.Bow
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass.Clothes
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass.Leather
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass.Weapon
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.抽象介面.EquipFactory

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