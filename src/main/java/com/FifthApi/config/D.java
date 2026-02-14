package com.FifthApi.config;

public class D {
    static int z;
    public static void main(String[] args) {
        try {
            int x=10;
            int y=0;
            z=x/y;
            //System.out.println(z);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        System.out.println(z);
    }
}
