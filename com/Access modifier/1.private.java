public class Main{
    public static void main(String[] args){
        A obj = new A(10, "kernel");
        //System.out.println(obj.num);//cant be accessed because that is private

        System.out.println(obj.getNum());//gives the num even if its private
        
    }
}

public class A{
    private int num;
    String name;
    int[] arr;

    public int getNum(){
        return num;
    }

    public void setNum(){
        this.num = num;
    }
    /*
    this two are getter and setter function that is used to access and modify the private variables

    */

    public A(int num, String name){
        this.num = num;
        this.name = name;
        this.arr = new int[num];
    }


}


