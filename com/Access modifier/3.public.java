public class Main{
    public static void main(String[] args){
        A obj = new A(10, "kernel");

        System.out.println(obj.getNum());
        
    }
}

/*
 this time the num is public it that means this num can be accessed from anywhere within same
 package or different package it can be accessed from  anywhere
*/
public class A{
    int num;
    String name;
    int[] arr;

    public A(int num, String name){
        this.num = num;
        this.name = name;
        this.arr = new int[num];
    }


}


