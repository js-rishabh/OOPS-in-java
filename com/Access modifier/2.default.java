public class Main{
    public static void main(String[] args){
        A obj = new A(10, "kernel");

        System.out.println(obj.getNum());
        
    }
}

/*
 this time the num is default its not private nor public that means num can be accessed in same package only
 if we try to aceess in another package it will throw an error.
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


