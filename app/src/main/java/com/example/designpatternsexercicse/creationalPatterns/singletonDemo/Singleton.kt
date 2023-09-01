package com.example.designpatternsexercicse.creationalPatterns

/**
 * 1. 貪婪單例模式 Greed Singleton
 * 一開始就建立物件，在 build Time，這樣只要一直回傳這個物件就是簡單的singleton
 * [singleton.gif]
 *
 * 缺點: 可能不需要在一開始就使用此資源，消耗很多資源
 */
object SingletonGreed {

    // 一開始就建立物件，這樣只要一直回傳這個物件就是簡單的singleton
    val instance: SingletonGreed = SingletonGreed  // 因為constructor已經private，所以需要另外提供方法讓其他程式調用這個類別
}

/**
 * 2. 在需要使用和呼叫getInstance時才花費資源初始化、多執行緒只創建單一物件
 *
 * 缺點: 有多執行緒同時呼叫getInstance，第一個Thread進入後，接續進入第二個Thread，所以會有兩個Thread 建立新物件
 */
class Singleton {
    private var instance: Singleton? = null
    fun getInstance0(): Singleton? {  // 因為constructor已經private，所以需要另外提供方法讓其他程式調用這個類別
        // 第一次被呼叫的時候instance等於null再建立物件
        if (instance == null) {
            instance = Singleton()
        }
        return instance
    }


    companion object {
        private var instance: Singleton? = null
        fun getInstance(): Singleton? {  // 因為constructor已經private，所以需要另外提供方法讓其他程式調用這個類別
            // 第一次被呼叫的時候instance等於null再建立物件
            if (instance == null) {
                instance = Singleton()
            }
            return instance
        }

        /**
         *  多執行緒時使用 synchronized 保證 singleton 一定是單一的建立不重複
         *  缺點: 執行效率變低，只需鎖住創建物件的時候
         */
        @Volatile private var instance2: Singleton? = null

        @Synchronized
        fun getInstanceSyn() = instance2 ?: Singleton().also { instance2 = it }

        /**
         *  加快程式效能，可以將 synchronized getInstance判斷的方法內
         */
        private var instance3: Singleton? = null
        fun getInstanceSyn2() =
            instance3 ?: synchronized(this) { instance3 ?: Singleton().also { instance3 = it } }
    }
}
