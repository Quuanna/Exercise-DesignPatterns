package com.example.designpatternsexercicse.c03.AbstractFactory.ex練習烘焙工廠.烘焙製造廠.繼承抽象類別

import com.example.designpatternsexercicse.c03.AbstractFactory.ex練習烘焙工廠.烘焙製造廠.抽象類別.Bakery


/**
 * 吐司製造廠
 */
class ToastFactory : Bakery() {

    override fun createFlour(amount: Int) {

//        val flour: IMaterial = Flour()
//        flour.name() = "cake flour"
//        flour.amount() = amount
//        return flour
    }

    override fun createOil(amount: Int) {
        TODO("Not yet implemented")
    }


}