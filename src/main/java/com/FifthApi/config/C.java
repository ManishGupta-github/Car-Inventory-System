package com.FifthApi.config;

public class C {
    public static void main(String[] args) {
        C c1=new C();
        int d=c1.test("manish",24);
        System.out.println(d);
    }
    private int test(String m,int n)
    {
        System.out.println(m+"and"+n);
        return 100;
    }
}
