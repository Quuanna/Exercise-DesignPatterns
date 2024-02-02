package com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.builder

import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.component.Form
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.component.Power

interface IRobotBuilder {
    fun buildForm(): Form // 外型
    fun buildPower(): Power // 動力
}
