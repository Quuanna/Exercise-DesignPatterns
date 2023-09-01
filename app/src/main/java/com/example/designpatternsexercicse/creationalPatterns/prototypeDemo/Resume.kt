package com.example.designpatternsexercicse.creationalPatterns.prototypeDemo


/**
 * 冒險者的履歷
 */
class Resume(
    var name: String?,
    var profession: String?,
    var level: Int?
) : Cloneable, CloneNotSupportedException() {

    private var experience: AdventureExperience? = null

    constructor(adventureExperience: AdventureExperience?) : this("", "", 0) {
        this.experience = adventureExperience?.clone() as? AdventureExperience
    }

    init {
        experience = AdventureExperience()
    }

    fun setExperience(date: String, location: String) {
        experience?.data = date
        experience?.location = location
    }

    fun display() {
        System.out.printf("冒險者：%s-%s 等級:%d \n", name, profession, level)
        System.out.printf("冒險經歷: %s %s \n", experience?.data, experience?.location)
        println()
    }


    /**
     * 直接 return super.clone() 不會得到最新的
     *
     * result:
     *      ============原型模式測試============
    ---第一份履歷---
    冒險者：捷克-見習道士 等級:1
    冒險經歷: 2023/09/03 赤黑王血池   -> 被最後一個覆蓋

    ---第二份履歷(複製上一份修改)---
    冒險者：捷克-見習道士 等級:5
    冒險經歷: 2023/09/03 赤黑王血池   -> 被最後一個覆蓋

    ---第三份履歷(複製第一份修改)---
    冒險者：捷克-殭屍道長 等級:1
    冒險經歷: 2023/09/03 赤黑王血池   -> 被最後一個覆蓋
     *
     */
//    @Throws(CloneNotSupportedException::class)
//    public override fun clone(): Any {
//        // 直接使用 super.clone()，不會得到新的 AdventureExperinece實體
//        return super.clone()
//    }

    /**
     *  發生問題原因
     *  冒險經歷會被全部都蓋掉，因預設的clone方法是 "淺複製"也就是只會複製String、int 基本型態，複製出來的是reference(參照)
     *
     *  修改方式
     *  clone方法讓冒險經歷可以被複製每次更新的職，而不是連動更新全部
     *
     *  result:
     *      ============原型模式測試============
    ---第一份履歷---
    冒險者：捷克-見習道士 等級:1
    冒險經歷: 2023/09/01 先靈島

    ---第二份履歷(複製上一份修改)---
    冒險者：捷克-見習道士 等級:5
    冒險經歷: 2023/09/02 隱龍窟

    ---第三份履歷(複製第一份修改)---
    冒險者：捷克-殭屍道長 等級:1
    冒險經歷: 2023/09/03 赤黑王血池
     */

    @Throws(CloneNotSupportedException::class)
    public override fun clone(): Any {
        // 直接使用 super.clone()，不會得到新的 AdventureExperinece實體
        val clone = Resume(experience)
        clone.name = this.name
        clone.profession = this.profession
        clone.level = this.level
        return clone
    }


}
