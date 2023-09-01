package com.example.designpatternsexercicse

import com.example.designpatternsexercicse.creationalPatterns.prototypeDemo.Resume
import org.junit.Test

/**
 * 原型模式-測式
 */
class ResumeTest {

    @Test
    @Throws(CloneNotSupportedException::class)
    fun test() {
        println("============原型模式測試============")

        // 建立[履歷表1]
        val resume = Resume("捷克", "見習道士", 1)
        resume.setExperience("2023/09/01", "先靈島")
        /**
         * 因此直接複製 "履歷表1" 做修改
         */
        // [履歷表2]跟[履歷表1]有許多相似的地方
        val resume2: Resume? = resume.clone() as? Resume
        resume2?.level = 5
        resume2?.setExperience("2023/09/02", "隱龍窟")

        // [履歷表3]跟[履歷表1]有許多相似的地方
        val resume3: Resume? = resume.clone() as? Resume
        resume3?.profession = "殭屍道長"
        resume3?.setExperience("2023/09/03", "赤黑王血池")

        println("---第一份履歷---")
        resume.display()
        println("---第二份履歷(複製上一份修改)---")
        resume2?.display()
        println("---第三份履歷(複製第一份修改)---")
        resume3?.display()
    }
}