package com.example.variable;

public class VariableDemo2 {
    public static void main(String[] args) {
        //1.记录我方攻击力
        int attack1 = 220;
        //2.定义我方防御力
        int defense1 = 85;
        //3.定义我方血量
        double blood1 = 1012.5;
        //4.定义我方技能加成
        double skill1 = 1.2;
        //5.记录对方攻击力
        int attack2 = 210;
        //6.定义对方防御力
        int defense2 = 80;
        //7.定义对方血量
        double blood2 = 1223.3;
        //8.定义对方技能加成
        double skill2 = 1.3;
        //一次攻击对面剩余多少血量
        double damage1 = attack1 - defense2;
        blood2 = blood2 - damage1;
        System.out.println(blood2);
        //我方第二次释放技能造成伤害
        double damage2 = attack1 * skill1 - defense2;
        blood2 = blood2 - damage2;
        System.out.println(blood2);
    }
}
