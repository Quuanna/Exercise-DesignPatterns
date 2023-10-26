package com.example.designpatternsexercicse.c03.AbstractFactory.ex練習烘焙工廠.原物料工廠.介面

/**
 *
 * 烘焙工廠 抽象關系
 * https://medium.com/wenchin-rolls-around/%E8%A8%AD%E8%A8%88%E6%A8%A1%E5%BC%8F-%E5%B7%A5%E5%BB%A0%E8%88%87%E6%8A%BD%E8%B1%A1%E5%B7%A5%E5%BB%A0-factory-abstract-factory-design-pattern-8c28d29cb3ac
 */
interface IMaterial {
    fun name(): String?
    fun amount(): Int?
    fun getIngredient(): String
}