class Shape {
    void printShape() {
        System.out.println("This is shape");
    }
}

class Rectangle extends Shape {
    void printRectangle() {
        System.out.println("This is rectangular shape");
    }
}

class Circle extends Shape {
    void printCircle() {
        System.out.println("This is circular shape");
    }
}

class Square extends Rectangle {
    void printSquare() {
        System.out.println("Square is a rectangle");
    }

    public static void main(String[] args) {
                System.out.println("Shriyanshu Kashyap - Roll No: 24csu194\n");

        Square sq = new Square();

        // Square ka method
        sq.printSquare();

        // Rectangle (parent) ka method
        sq.printRectangle();

        // Shape (super parent) ka method
        sq.printShape();
    }
}
