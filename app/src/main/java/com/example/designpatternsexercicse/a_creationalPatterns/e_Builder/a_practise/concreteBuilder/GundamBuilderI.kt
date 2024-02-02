package com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.concreteBuilder

import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.builder.IRobotBuilder
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.component.Form
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.component.Power
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.component.Weapon

class GundamBuilderI : IRobotBuilder {
    override fun buildForm(): Form {
        // 這邊可以想像成用工廠類別可以創造很多種不同的外型
        return Form("鋼彈")
    }

    override fun buildPower(): Power {
        // 這邊可以想像成用工廠類別可以創造不同的動力系統
        return Power("亞哈反應爐", "Beta發電機", "氫電池")
    }

    companion object {
        fun buildWeapon(): Weapon {
            // 這邊可以想像成用工廠類別可以創造不同的武器
            return Weapon(arrayListOf("60mm火神砲", "突擊長矛", "薩克機槍", "光束劍"))
        }
    }

}