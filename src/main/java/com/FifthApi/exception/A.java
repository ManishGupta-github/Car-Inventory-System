package com.FifthApi.exception;

import org.springframework.util.DigestUtils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class A {

    public static void main(String[] args) throws IOException {
        File f1=new File("E://Yuvi//aa.txt");
        FileReader f2=new FileReader(f1);
        BufferedReader b2=new BufferedReader(f2);
//        char[] c=new char[(int)f1.length()];
//         b2.read(c);
//        for(char er:c)
//        {
//            System.out.print(er);
//        }
        System.out.println(b2.readLine());
        System.out.println(b2.readLine());
        System.out.println(b2.readLine());


    }
}
