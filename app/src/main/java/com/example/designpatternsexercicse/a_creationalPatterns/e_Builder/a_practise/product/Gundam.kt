package com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.product

import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.component.Form
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.component.Power
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.component.Weapon


class Gundam {
    var form: Form? = null // 外型
        set(value) {
            if (value != null) field = value
        }
    var power: Power? = null // 動力
        set(value) {
            if (value != null) field = value
        }
    var weapon: Weapon? = null //武器
        set(value) {
            if (value != null) field = value
        }

    // 展示機器人
    fun display() {
        println("機器人外型：$form")
        println("機器人動力：$power")
        println("機器人武器：$weapon")
    }

}