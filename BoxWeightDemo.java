public class BoxWeightDemo {
    public static void main(String[] args) {
        System.out.println("Shriyanshu Kashyap - Roll No: 24csu194\n");

        // Using parameterized constructor
        BoxWeight bw1 = new BoxWeight(2, 3, 4, 5);
        System.out.println("Box 1:");
        bw1.display();

        // Using copy constructor
        BoxWeight bw2 = new BoxWeight(bw1);
        System.out.println("\nBox 2 (Copied from Box 1):");
        bw2.display();

        // Using setters
        bw2.setWidth(5);
        bw2.setHeight(6);
        bw2.setDepth(7);
        bw2.setWeight(10);
        System.out.println("\nBox 2 (After modification):");
        bw2.display();
    }
}
