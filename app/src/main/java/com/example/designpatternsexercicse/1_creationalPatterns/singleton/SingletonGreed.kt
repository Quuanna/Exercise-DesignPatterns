package com.example.designpatternsexercicse.`1_creationalPatterns`.singleton

/**
 * 貪婪單例模式 Greed Singleton
 * 一開始就建立物件，在 build Time，這樣只要一直回傳這個物件就是簡單的singleton
 * 缺點: 可能不需要在一開始就使用此資源，消耗很多資源
 */
// private constructor，這樣其他物件就沒辦法直接用new來取得新的實體
object SingletonGreed {
    // 一開始就建立物件，這樣只要一直回傳這個物件就是簡單的singleton
    private val instance: SingletonGreed = SingletonGreed

    // 因為constructor已經private，所以需要另外提供方法讓其他程式調用這個類別
    fun getInstance(): SingletonGreed {
        return instance
    }
}