package com.example.designpatternsexercicse.a_creationalPatterns.a_singleton


/**
 * 在需要使用和呼叫getInstance時才花費資源初始化、多執行緒只創建單一物件
 *
 *  private constructor() 不提供外部建立Singleton
 *  因為constructor已經private，所以需要另外提供方法讓其他程式調用這個類別
 */
class Singleton private constructor() {

    companion object {
        /**
         *
         * 第一次被呼叫的時候instance等於null再建立物件
         * - 缺點: 有多執行緒同時呼叫getInstance，第一個Thread進入後，接續進入第二個Thread，所以會有兩個Thread 建立新物件
         */
        private var instance: Singleton? = null
        fun getInstance(): Singleton? {
            if (instance == null) {
                instance = Singleton()
            }
            return instance
        }

        /**
         *  多執行緒時使用 synchronized 保證 singleton 一定是單一的建立不重複
         *  - 缺點: 執行效率變低，只需鎖住創建物件的時候
         */
        @Volatile private var instance2: Singleton? = null
        @Synchronized
        fun getInstanceSyn() = instance2 ?: Singleton().also { instance2 = it }

        /**
         *  加快程式效能，可以將 synchronized getInstance判斷的方法內
         */
        private var instance3: Singleton? = null
        fun getInstanceSyn2() =
            instance3 ?: synchronized(this) {
                instance3 ?: Singleton().also {
                    instance3 = it
                }
            }
    }
}

class SingletonTestThread(private val id: String?): Thread() {
    override fun run() {
        val singleton = Singleton.getInstance()
        if (singleton != null) {
            // 用hashCode判斷前後兩次取到的Singleton物件是否為同一個
            println("$id = 產生 Singleton ${singleton.hashCode()}")
        }
    }
}


fun main() {

    /**
     *  1. 單執行緒的時候，s1與s2確實為同一個物件
     */
    println("1-2. 單執行緒的時候，s1與s2確實為同一個物件")
    val s1 = Singleton.getInstance()
    val s2 = Singleton.getInstance()
    println("s1: ${s1.hashCode()}")
    println("s2: ${s2.hashCode()}")
    println("================================")

    /**
     * 2. 多執行緒下只建立同一個物件
     */
    println("2-1.多執行緒下只建立同一個物件")
    val syn1 = Singleton.getInstanceSyn()
    val syn2 = Singleton.getInstanceSyn()
    println("syn1: ${syn1.hashCode()}")
    println("syn2: ${syn2.hashCode()}")
    println("================================")

    println("2-2.多執行緒下只建立同一個物件")
    val syn11 = Singleton.getInstanceSyn2()
    val syn22 = Singleton.getInstanceSyn2()
    println("syn11: ${syn11.hashCode()}")
    println("syn22: ${syn22.hashCode()}")
    println("================================")

    /**
     * 3. 兩個執行緒同時執行，產生兩個物件
     *   println:
     *      Theard1 = 產生 Singleton 932607259
     *      Theard2 = 產生 Singleton 1740000325
     */
    println("3-1. 兩個執行緒同時執行，產生兩個物件")
    val t1: Thread = SingletonTestThread("Theard1")
    val t2: Thread = SingletonTestThread("Theard2")
    t1.start() // run
    t2.start()
}
