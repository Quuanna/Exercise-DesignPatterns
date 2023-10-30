package com.example.designpatternsexercicse.c03.AbstractFactory.練習3.client

import com.example.designpatternsexercicse.c03.AbstractFactory.練習3.介面.ProductAbstractFactory

class FactoryClient1(val factory: ProductAbstractFactory) {

    fun someOperation() {
        val pa = factory.createProductA()
        val pb = factory.createProductB()
    }
}