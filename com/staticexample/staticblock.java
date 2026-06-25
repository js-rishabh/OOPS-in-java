package com.staticexample;

public class staticblock {
    static int a = 4;
    static int b;

    static{
        //this is static block used to intialize static variables
        //it runs only once when the class is loaded
        System.out.println("this is static block");
        b = a * 4;
    }

    public static void main(String[] args) {
        System.out.println(a);
        System.out.println(b);
    }
}