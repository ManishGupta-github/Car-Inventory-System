package com.FifthApi.exception;

import java.io.*;

public class B {
    public static void main(String[] args) throws IOException {
//        FileWriter fw=new FileWriter("E://Yuvi//aa.txt");
//        fw.write(97);
//        fw.write("mike\\n");
//        fw.write("\n");
//        fw.write("100");
//        char[] x={'a','b','c'};
//        fw.write(x);
//        fw.close();
        B b1=new B();
        b1.r();


    }
    public void r() throws IOException {
        FileWriter f1=new FileWriter("E:\\Yuvi\\aa.txt");
        BufferedWriter f2=new BufferedWriter(f1);
        f2.write(122);
        f2.newLine();
        f2.write("Hello World");
        f2.close();
    }

}
