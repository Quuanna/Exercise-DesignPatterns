# DesignPatternsExercicse

## SimpleFactory

靜態Factory，通常是共同介面，根據傳入不同物件，回傳不同物件，不需去理解實際產生結果過程，是最簡單模式。
**缺點**是違反開放/封閉原則(OCP)，所以不能算是健全的設計模式

- 目的：定義一個簡單工廠，傳入不同的參數取得不同的類別物件
- 根據傳入不同物件，回傳不同物件，不需去理解實際產生結果過程
- 新增項目連動更新 TraininhCampFactory 對Type 的判斷，修改Factory 直接違反OCP 開放封閉原則

![螢幕擷取畫面 2023-10-25 164635](https://github.com/Quuanna/DesignPatternsExercicse/assets/36694083/c140e9b0-fd16-468e-a7e4-48c9bbf5df97)

## Factory

建立介面規範實做方要返回哪種產品，實作產出產品交出，TODO 

- 目的:提供一個工廠介面，將產生實體的程式碼交由子類別各自實現
- 提升為"概念"，透過介面去實作，實作互相不干擾

![螢幕擷取畫面 2023-10-25 174152](https://github.com/Quuanna/DesignPatternsExercicse/assets/36694083/8ce6f48f-4564-4af1-a144-4cc9ac9dac70)

## Factory vs SimpleFactory 差異
### Factory : 進而提升概念介面，定義後再由子類別實作
### SimpleFactory : Factory 負責實作，利用判斷方式產生產品
