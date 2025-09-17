class BoxWeight extends Box {
    float weight;

    // No-arg constructor
    BoxWeight() {
        super();   // calls Box()
        weight = 0;
    }

    // Parameterized constructor
    BoxWeight(float w, float h, float d, float we) {
        super(w, h, d);   // calls Box(w,h,d)
        weight = we;
    }

    // Copy constructor
    BoxWeight(BoxWeight bw) {
        super(bw);   // calls Box(Box)
        this.weight = bw.weight;
    }

    // Getter and Setter for weight
    public float getWeight() { return weight; }
    public void setWeight(float we) { this.weight = we; }

    public void display() {
        displayVolume();
        System.out.println("Weight of Box: " + weight);
    }
}
