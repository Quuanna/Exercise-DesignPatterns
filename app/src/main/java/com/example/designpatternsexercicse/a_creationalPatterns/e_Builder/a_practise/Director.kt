package com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise

import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.builder.IRobotBuilder
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.concreteBuilder.GundamBuilderI.Companion.buildWeapon
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.product.Gundam
import com.example.designpatternsexercicse.a_creationalPatterns.e_Builder.a_practise.product.Marbles

class Director(private val builder: IRobotBuilder) {

    fun builderRobot(make: RobotType): Any {
        var robot: Any? = null
        when (make) {
            RobotType.GUNDAM -> {
                robot = Gundam().apply {
                    form = builder.buildForm()
                    power = builder.buildPower()
                    weapon = buildWeapon()
                }
            }

            RobotType.MARBLES -> {
                robot = Marbles().apply {
                    form = builder.buildForm()
                    power = builder.buildPower()
                }
            }
        }
        return robot
    }

}