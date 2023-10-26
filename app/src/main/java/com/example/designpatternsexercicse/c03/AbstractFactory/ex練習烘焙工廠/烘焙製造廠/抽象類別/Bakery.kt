package com.example.designpatternsexercicse.c03.AbstractFactory.ex練習烘焙工廠.烘焙製造廠.抽象類別



/**
 * 烘焙原物料製造廠
 * 抽象工廠
 */
abstract class Bakery {

    abstract fun createFlour(amount: Int)
    abstract fun createOil(amount: Int)
}