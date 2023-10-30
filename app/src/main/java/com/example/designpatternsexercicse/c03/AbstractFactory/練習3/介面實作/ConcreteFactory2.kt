package com.example.designpatternsexercicse.c03.AbstractFactory.練習3.介面實作

import com.example.designpatternsexercicse.c03.AbstractFactory.練習3.介面.ProductAbstractFactory
import com.example.designpatternsexercicse.c03.AbstractFactory.練習3.抽象類別.ProductA
import com.example.designpatternsexercicse.c03.AbstractFactory.練習3.抽象類別.ProductB
import com.example.designpatternsexercicse.c03.AbstractFactory.練習3.繼承抽象類別.ProductA2
import com.example.designpatternsexercicse.c03.AbstractFactory.練習3.繼承抽象類別.ProductB2

class ConcreteFactory2: ProductAbstractFactory {

    override fun createProductA(): ProductA {
        val producta = ProductA2()
        producta.name = ""
        producta.number = ""
        return producta
    }

    override fun createProductB(): ProductB {
        val productb = ProductB2()
        productb.name = ""
        productb.number = ""
        return productb
    }
}