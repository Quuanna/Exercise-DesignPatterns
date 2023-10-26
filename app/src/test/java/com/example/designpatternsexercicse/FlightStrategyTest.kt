//package com.example.designpatternsexercicse
//
//import com.example.designpatternsexercicse.behavioralPatterns.strategyDemo.example.data.Village
//import com.example.designpatternsexercicse.behavioralPatterns.strategyDemo.example.implementation.SortVillageByArea
//import com.example.designpatternsexercicse.behavioralPatterns.strategyDemo.example.implementation.SortVillageByID
//import com.example.designpatternsexercicse.behavioralPatterns.strategyDemo.example.implementation.SortVillageByName
//import com.example.designpatternsexercicse.behavioralPatterns.strategyDemo.example.implementation.SortVillageByPopulation
//import com.example.designpatternsexercicse.behavioralPatterns.strategyDemo.exercise.Adventurer
//import com.example.designpatternsexercicse.behavioralPatterns.strategyDemo.exercise.implementation.NormalAttack
//import com.example.designpatternsexercicse.behavioralPatterns.strategyDemo.exercise.implementation.UseItem
//import com.example.designpatternsexercicse.behavioralPatterns.strategyDemo.exercise.implementation.UseSkill
//import org.junit.Test
//import java.util.Collections
//
///**
// * 策略模式 - 測試
// */
//class FlightStrategyTest {
//
//    @Test
//    fun exerciseTest() {
//        // 呼叫冒險者
//        val ad = Adventurer()
//
//        // 史萊姆用一般攻擊就可以
//        println("出現史萊姆>>>")
//        ad.choiceStrategy(NormalAttack())
//        ad.attack()
//        println()
//
//        // 下一個較厲害敵人
//        println("巨大史萊姆")
//        ad.choiceStrategy(UseSkill())
//        ad.attack()
//        println()
//
//
//        println("巨大刀槍不入史萊姆")
//        ad.choiceStrategy(UseItem())
//        ad.attack()
//        println()
//
//    }
//
//    @Test
//    fun exercise01Test() {
//
//    }
//
//    @Test
//    fun strategyComparator() {
//        println("==========策略模式排序測試==========")
//
//        // 準備三個村莊的資料
//        val appleFarm = Village(3, "apple farm", 32, 5.1)
//        val barnField = Village(1, "barn field", 22, 1.7)
//        val capeValley = Village(2, "cape valley", 10, 10.2)
//
//        val data: Triple<Village, Village, Village> = Triple(appleFarm, barnField, capeValley)
//        val list = data.toList()
//
//        println("沒排序過的資料")
//        showItemPrintln(list)
//        println("--------根據ID排序-----------")
//        Collections.sort(list, SortVillageByID())
//        showItemPrintln(list)
//        println("--------根據名子排序----------")
//        Collections.sort(list, SortVillageByName())
//        showItemPrintln(list)
//        println("--------根據人口排序----------")
//        Collections.sort(list, SortVillageByPopulation())
//        showItemPrintln(list)
//        println("--------根據面積排序----------")
//        Collections.sort(list, SortVillageByArea())
//        showItemPrintln(list)
//    }
//
//    private fun showItemPrintln(list: List<Village>) {
//        list.forEach {
//            println(it)
//        }
//    }
//
//}