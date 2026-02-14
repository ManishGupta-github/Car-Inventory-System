package com.FifthApi.payload;

import org.springframework.http.converter.json.GsonBuilderUtils;

public class B {
    public static void main(String[] args) {
        A a1=new A(10);
        System.out.println(a1.getX());
    }

}
