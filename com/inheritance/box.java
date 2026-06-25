package com.inheritance;

class Box{
    double l;
    double h;
    double w;

    Box(){
        l = -1;
        w = -1;
        h = -1;
    }

    Box(double side){
        this.l = side;
        this.w = side;
        this.h = side;
    }
    Box(double l, double h, double w){
        this.l = l;
        this.w = w;
        this.h = h;
    }
    public void out(){
        System.out.println("class is running");
    }
}