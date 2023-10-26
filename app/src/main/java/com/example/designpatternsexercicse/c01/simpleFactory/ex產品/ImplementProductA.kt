package com.example.designpatternsexercicse.c01.simpleFactory.ex產品

class ImplementProductA: Product {
    override fun getType(): ProductType {
        return ProductType.PRODUCT_A
    }
}