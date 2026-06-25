package com.kunal.staticexample;

public class main {
    public static void main(String[] args) {
        human kunal = new human(20, "kunal", 50000, false);
        human rahul = new human(25, "rahul", 60000, true);

    }

    //static method : this is not dependent on objects-
    static void fun(){
        greeting();//this is wrong because static method cannot access non static method

        System.out.println("this is fun");

        {
        //this will only work if we create an object of the class
        // Main obj = new Main();
        // obj.greeting();
        }
    }

    //non static method
    void greeting(){
        fun(); // this is allowed i.e, we can call the static method from non static method
        System.out.println("hello");
    }
}
