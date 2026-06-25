class Box {
    double l;
    double h;
    double w;

    
    Box() {
        this.l = -1;
        this.w = -1;
        this.h = -1;
    }

    Box(double side) {
        this.l = side;
        this.w = side;
        this.h = side;
    }

    Box(double l, double h, double w) {
        this.l = l;
        this.h = h;
        this.w = w;
    }

    Box(Box old) {
        this.l = old.l;
        this.h = old.h;
        this.w = old.w;
    }

    public void out() {
        System.out.println("class is running");
    }
}

class BoxWeight extends Box {
    double weight;

    BoxWeight() {
        super();
        this.weight = -1;
    }

    BoxWeight(double l, double h, double w, double weight) {
        super(l, h, w);//calls the constructor of parent class     
        this.weight = weight;
    }

    BoxWeight(BoxWeight other) {
        super(other);
        this.weight = other.weight;
    }
}


public class Main {
    public static void main(String[] args) {

        Box box1 = new Box(4.6, 7.9, 9.9);
        Box box2 = new Box(box1);

        System.out.println(box1.w + " " + box1.h);

        BoxWeight bw = new BoxWeight(2, 3, 4, 10);

        Box box5 = new BoxWeight(2,4,7,6);// can only access the box that is  parent class variables 

        BoxWeight box6 = new Box(2,4,6);
        /* 
         this will throw an error cause refrence variable is type of BoxWeight and object is type of Box 
         so this missmatch will lead to an error
         you are trying to refrence a child too parent 

         why problem is arising?
         there are variables in both parent and child classes 
         you are given access to variables that are in the  ref type i.e, BoxWeight
         hence, you should access to weight variable 
         this also means, that the ones you are trying to access should be initialised
         but here, when the obj itself is of type parent class, how will you call the constructor?
        */

        
        /*
         we can access super class variables with super and this keyword but the differenvce in both is that 
        */

    }
}