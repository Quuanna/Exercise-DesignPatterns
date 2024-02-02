package com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.component

class Power(
    private val mainPower: String?,
    private val subPower: String?,
    private val battery: String?
) {

    override fun toString(): String {
        return "{主動力：$mainPower , 副動力:$subPower ,電池：$battery}"
    }
}