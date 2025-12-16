public class Park {

    private String name;
    private ShapeType shape;
    private double width, depth;

    public Park(String name, double width, double depth) {
        this.name = name;
        this.shape = ShapeType.RECTANGLE;
        this.width = width;
        this.depth = depth;
    }

    public double getArea() {
        return width * depth;
    }

    @Override
    public String toString() {
        return name + " | Area: " + (int) getArea() + " su";
    }
}
