package com.example.designpatternsexercicse.c01.simpleFactory.ex產品

class ImplementProductB: Product {
    override fun getType(): ProductType {
       return ProductType.PRODUCT_B
    }
}