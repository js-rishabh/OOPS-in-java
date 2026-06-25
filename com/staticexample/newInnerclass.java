package com.staticexample;

class Test{
    static String name;
    Test(String name){
        Test.name = name;
    }  
}

class InnerClass{
    public static void main(String[] args){
        Test a = new Test("kunal");// flow of code #1. name = kunal
        Test b = new Test("rahul");// flow of code #2. name = rahul

        System.out.println(a.name);// prints rahul
        System.out.println(b.name);// prints rahul
        /*
        why this happens?
        because the variable name is static and it is not dependent on objects
        OUTPUT:
        rahul
        rahul
        */

    }
//in file newInnerclass2.java we will see the opposite of this
}