package com.example.designpatternsexercicse.c01.simpleFactory.ex產品

class SimpleFactory {
    companion object {

        fun product(type: ProductType): Product {
            return when (type) {
                ProductType.PRODUCT_A -> ImplementProductA()
                ProductType.PRODUCT_B -> ImplementProductB()
            }
        }
    }
}