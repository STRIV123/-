package com.example.variable;

public class VariableDeam1 {
    public static void main(String[] args){
 /*               微信余额0元
                支付宝余额10元
                银行卡余额20元
                问题一；现在有多少钱
                问题二微信收了10元，又发了2元，余额多少*/
        //定义微信余额
        double a = 0;
        //定义支付宝yue
        double b = 10;
        //定义银行卡余额
        double c = 20;
        //输出一共有多少钱
        System.out.println(a + b + c);
        //微信收了10元
        a = a + 10;
        System.out.println(a);
        a = a - 2;
        System.out.println(a);

    }
}
