package com.example.designpatternsexercicse.c03.AbstractFactory.練習3.介面

import com.example.designpatternsexercicse.c03.AbstractFactory.練習3.抽象類別.ProductA
import com.example.designpatternsexercicse.c03.AbstractFactory.練習3.抽象類別.ProductB

interface ProductAbstractFactory {
    fun createProductA(): ProductA
    fun createProductB(): ProductB
}