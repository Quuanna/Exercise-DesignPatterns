package com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.component

class Weapon(private val list: ArrayList<String?>) {
    override fun toString(): String {
        return list.toString()
    }
}