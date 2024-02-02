# DesignPatternsExercise

## Singleton
單例模式同時解決了兩個問題， 所以違反了單一職責原則：
1. 

## SimpleFactory

靜態Factory，通常是共同介面，根據傳入不同物件，回傳不同物件，不需去理解實際產生結果過程，是最簡單模式。
**缺點**是違反開放/封閉原則(OCP)，所以不能算是健全的設計模式

- **目的**：定義一個簡單工廠，傳入不同的參數取得不同的類別物件
- 根據傳入不同物件，回傳不同物件，不需去理解實際產生結果過程
- 新增項目連動更新 SimpleFactory 對Type 的判斷，需修改就會直接違反開放封閉原則(OCP)

例如:
1. 冒險者類型介面 - 告訴別人你是哪種冒險者
2. 冒險者訓練營(SimpleFactor) - static function 帶入實作類型 回傳 實作interface產生的結果

![螢幕擷取畫面 2023-10-25 164635](https://github.com/Quuanna/DesignPatternsExercicse/assets/36694083/c140e9b0-fd16-468e-a7e4-48c9bbf5df97)

---------------------------------------------------------------------------------

## Factory

建立介面規範實做方要返回哪種產品，實作產出產品交出，新增時在建立class實做對應的職業、對應的訓練營
- **目的** : 提供一個工廠介面，將產生實體的程式碼交由子類別各自實現
- 提升為"概念"，透過介面類型不同去實作，實作互相不干擾
- **改善** : SimpleFactory新增會需要調整判斷類型，共同介面產出不同類型，Factory改良違反開放/封閉原則(OCP)

例如:
1. 訓練營工廠介面 : 冒險者訓練營(這只是一個概念或規範，要訓練什麼，怎麼訓練留給子類別實作)
2. 冒險者工廠介面 : 冒險者類型(告訴別人你是哪種冒險者)

![Factory](https://github.com/Quuanna/DesignPatternsExercicse/assets/36694083/e92219e8-bcc9-4940-8555-316a30778811)

---------------------------------------------------------------------------------

## Factory vs SimpleFactory 差異

- Factory : 進而提升概念介面，定義後再由子類別實作
- SimpleFactory : 負責實作，利用判斷方式產生產品
---------------------------------------------------------------------------------

## AbstractFactory

注重產品的抽象關係，像是戰鬥營中武器、衣服本來就是不相關的兩種物品，但這兩種物品屬於冒險者的裝備，因此就有了這層抽象關係

- **目的** : 用一個工廠介面來產生一系列相關的物件，但實際建立哪些物件由實作工廠的子類別來實現
- **改善** : Factory在不斷新增和擴建時，會需要不斷新增介面和實作class，就會越來越複雜，透過Abstract關係去做分類

### 例如: 
1.  裝備工廠 Factory
       - interface 裝備工廠介面 : interface EquipFactory 定義每一間工廠應該生產哪些東西，ex製造武器、製造衣服
       - implements 專門生產**弓箭手裝備**的工廠(ConcreteFactory) : class ArcherEquipFactory implements EquipFactory 設定對應的裝備
       - implements 專門生產**鬥士裝備**的工廠(ConcreteFactory) : class WarriorEquipFactory implements EquipFactory 設定對應的裝備
2.  abstract class Product(共通)
       - 武器介面 : abstract class Weapon 定義設定攻擊力、攻擊範圍的方法，以及取得定義狀態方法
       - 上衣介面 : abstract class Clothes 定義設定防禦力的方法，以及取得定義狀態方法7.
3.  ConcreteProduct 繼承對應的抽象介面，自訂義新增自有的特殊功能方法
       - 弓-弓箭手武器 : class Bow extends Weapon
       - 長劍-鬥士的武器 : class LongSword extends Weapon
       - 皮甲-弓箭手上衣 : class Leather extends Clothes
       - 盔甲-鬥士上衣 : class Armor extends Clothes

![螢幕擷取畫面 2023-10-26 163736](https://github.com/Quuanna/DesignPatternsExercicse/assets/36694083/1ddf8495-2f90-4831-acf1-c49fad99d3aa)


### 與抽象工廠無關，為了測試用，裝備生產後使用
例如: 當訓練出冒險者後需要給予裝備，冒險者訓練 -> 建立裝備工廠 -> 提供冒險營裝備
1. 抽象類別 abstract class Adventurer 宣告裝備屬性、設定裝備
2. 繼承抽象類別的職業類別 Warrior、Archer 自訂義新增自有方法、覆寫原本方法內容
3. 介面 interface TrainingCamp 定義規範
4. 實作類別 WarriorTrainingCamp、ArcherTrainingCamp，實作規範方法訓練完成，
   - 建立對應得職業工廠實作來拿取裝備
   - 建立對應的職業塞給對應裝備

![螢幕擷取畫面 2023-10-26 163820](https://github.com/Quuanna/DesignPatternsExercicse/assets/36694083/d2b5e953-e71a-4f87-95d2-66dad0050c49)

---------------------------------------------------------------------------------

## AbstractFactory vs Factory 差異

- Factory : 注重如何產生物件，例如弓箭手訓練營只需產出弓箭
- Abstract : 注重產品的抽象關係 

