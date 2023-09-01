package com.example.designpatternsexercicse.creationalPatterns.prototypeDemo

/**
 * 冒險者的冒險經歷
 */
class AdventureExperience: Cloneable {
    var data: String = ""
    var location: String = ""

    @Throws(CloneNotSupportedException::class)
    public override fun clone(): Any {
        return super.clone()
    }
}