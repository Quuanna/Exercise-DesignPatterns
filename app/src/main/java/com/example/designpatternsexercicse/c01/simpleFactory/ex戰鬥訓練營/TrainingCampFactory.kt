package com.example.designpatternsexercicse.c01.simpleFactory.ex戰鬥訓練營

/**
 * SimpleFactory 又稱靜態Factory，通常會有共同的介面
 * 根據傳入不同物件，回傳不同物件，不需去理解實際產生結果過程
 *
 * 是最簡單模式，缺點是違反開放/封閉原則(OCP)，所以不能算是健全的設計模式
 * 例如新增新型態時，需要改TrainingCamp中程式碼，即是違反(OCP)
 */

/**
 *  冒險者訓練營(SimpleFactor)
 * 雖然直接在When中新增，但在class中修改，違反開放/封閉原則()
 */
class TrainingCampFactory {
    companion object {
        fun trainAdventurer(type: EnumAdventurerType): Adventurer {
            return when(type) {
                EnumAdventurerType.ARCHER -> {
                    println("訓練一個弓箭手")
                    ImplementationArcher()
                }
                EnumAdventurerType.WARRIOR -> {
                    println("訓練一個鬥士")
                    ImplementationWarrior()
                }
                EnumAdventurerType.PRIEST -> {
                    println("訓練一個牧師")
                    ImplementationPriest()
                }
                EnumAdventurerType.LEADER -> {
                    println("訓練一個領隊")
                    ImplementationLeader()
                }
            }
        }
    }
}