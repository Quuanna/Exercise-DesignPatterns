package com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.抽象介面

import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass.Clothes
import com.example.designpatternsexercicse.creationalPatterns.factoryType.abstractFactoryDemo.abstractClass.Weapon

/**
 * 抽象裝備工廠介面 - 定義每一間工廠應該生產那些東西
 *
 * 收斂 abstract Factory
 */
interface EquipFactory {

    /**
     * 製造武器
     */
    fun productWeapon(): Weapon?
    /**
     * 製造衣服
     */
    fun productArmor(): Clothes?

}

