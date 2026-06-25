package com.staticexample;

public class human {
    int age;
    String name;
    int salary;
    boolean isMarried;

    //int population; //for other hummans 
    static int population;

    static void message(){
        System.out.println("hello");
        System.out.println(this.name);//this is wrong, we cannot use this keyword in static method
        //because static method is not dependent on objects and you are in static method that doesnt 
        //require object to be called
    }

    public human(int age, String name, int salary, boolean isMarried) {
        this.age = age;
        this.name = name;
        this.salary = salary;
        this.isMarried = isMarried;
        human.population += 1;//since this is static, it is not dependent on objects thats why we do not use this keyword
    }
}