class Box {
    float width, height, depth;

    // No-arg constructor
    Box() {
        width = height = depth = 0;
    }

    // Parameterized constructor
    Box(float w, float h, float d) {
        width = w;
        height = h;
        depth = d;
    }

    // Copy constructor
    Box(Box b) {
        this.width = b.width;
        this.height = b.height;
        this.depth = b.depth;
    }

    // Getters and Setters
    public float getWidth() { return width; }
    public void setWidth(float w) { this.width = w; }

    public float getHeight() { return height; }
    public void setHeight(float h) { this.height = h; }

    public float getDepth() { return depth; }
    public void setDepth(float d) { this.depth = d; }

    // Method to calculate volume
    public float volume() {
        return width * height * depth;
    }

    public void displayVolume() {
        System.out.println("Volume of Box: " + volume());
    }
}
