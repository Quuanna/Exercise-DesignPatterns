package com.example.designpatternsexercicse

import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.Director
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.product.Gundam
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.RobotType
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.concreteBuilder.GundamBuilderI
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.concreteBuilder.MarblesBuilderI
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.product.Marbles
import org.junit.Test

class IRobotBuilderTest {
    @Test
    fun gundamTest() {
        val director = Director(GundamBuilderI())
        val robot = director.builderRobot(RobotType.GUNDAM) as? Gundam
        robot?.display()
    }

    @Test
    fun marblesTest() {
        val director = Director(MarblesBuilderI())
        val robot = director.builderRobot(RobotType.MARBLES) as? Marbles
        robot?.display()
    }
}