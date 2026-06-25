package com.staticexample;




public class staticblock {
    static class Inner{
        String name;
        
        Inner(String name){
            this.name = name;
        }
    }

    public static void main(String[] args) {
        Inner a = new Inner("rishabh");
        System.out.println(a.name);//now iNNER class is static therefore it will work
    }
}


{
//this willl not work

// public class Outer {
//     class Inner{
//         String name;
        
//         Inner(String name){
//             this.name = name;
//         }
//     }

//     public static void main(String[] args) {
//         Inner a = new Inner("rishabh"); this throws error cause  class Inner depends upon class Outer 
//     }
// }
}