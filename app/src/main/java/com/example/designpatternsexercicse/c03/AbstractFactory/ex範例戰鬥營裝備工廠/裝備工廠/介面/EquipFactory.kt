package com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.介面

import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.抽象類別.Clothes
import com.example.designpatternsexercicse.c03.AbstractFactory.ex範例戰鬥營裝備工廠.裝備工廠.抽象類別.Weapon

/**
 * 裝備工廠介面(Factory)-定義每一間工廠應該生產哪些東西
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

