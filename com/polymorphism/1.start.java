class Shapes {
    public void area(){
        System.out.println("we are in shape");
    }
}

class Triangle extends Shapes {
    public void area(){
        System.out.println("area = 1/2 * b * h");
    }
}

class Square extends Shapes {
    public void area(){
        System.out.println("area  = a * a");
    }
}

class Circle extends Shapes {
    public void area(){
        System.out.println("area = pi * r * r");
    }
}

class Main {
    public static void main(String args[]){
        Shapes shape = new Shapes();
        Triangle triangle = new Triangle();
        Square sq = new Square();

        shape.area();
        triangle.area();
        sq.area();

        /*
         the function is same but the way they are behaving is different this is known as polymorphism
        */

    }
}