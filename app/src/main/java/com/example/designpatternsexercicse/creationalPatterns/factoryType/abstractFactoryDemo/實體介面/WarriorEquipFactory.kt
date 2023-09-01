package com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.實體介面

import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass.Armor
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass.Clothes
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass.LongSword
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass.Weapon
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.抽象介面.EquipFactory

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
        val armor = Armor()
        armor.def = 10
        return armor
    }
}