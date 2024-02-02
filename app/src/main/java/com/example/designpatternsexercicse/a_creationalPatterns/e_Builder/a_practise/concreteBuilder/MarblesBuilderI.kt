package com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.concreteBuilder

import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.builder.IRobotBuilder
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.component.Form
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.component.Power

class MarblesBuilderI : IRobotBuilder {
    override fun buildForm(): Form {
        // 這邊可以想像成用工廠類別可以創造很多種不同的外型
        return Form("彈珠")
    }

    override fun buildPower(): Power {
        return Power("亞哈反應爐", "Beta發電機", "氫電池")
    }
}