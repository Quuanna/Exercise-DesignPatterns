# DesignPatternsExercicse

## SimpleFactory

靜態Factory，通常是共同介面，根據傳入不同物件，回傳不同物件，不需去理解實際產生結果過程，是最簡單模式。
**缺點**是違反開放/封閉原則(OCP)，所以不能算是健全的設計模式

- 目的：定義一個簡單工廠，傳入不同的參數取得不同的類別物件
- 根據傳入不同物件，回傳不同物件，不需去理解實際產生結果過程
- 新增項目連動更新 TraininhCampFactory 對Type 的判斷，修改Factory 直接違反OCP 開放封閉原則

![螢幕擷取畫面 2023-10-25 164635](https://github.com/Quuanna/DesignPatternsExercicse/assets/36694083/c140e9b0-fd16-468e-a7e4-48c9bbf5df97)
