public class Plot {

    protected String plotId;
    protected PlotType type;
    protected ShapeType shape;

    protected double width, depth;
    protected double front, back;
    protected double w1, d1, w2, d2;

    protected boolean available = true;

    public Plot(int street, int number, PlotType type, ShapeType shape) {
        this.plotId = street + "-" + String.format("%03d", number);
        this.type = type;
        this.shape = shape;

        if (shape == ShapeType.RECTANGLE) {
            width = 30;
            depth = 50;
        } else if (shape == ShapeType.TRAPEZOID) {
            front = 30;
            back = 40;
            depth = 50;
        }
    }

    public double getArea() {
        switch (shape) {
            case RECTANGLE:
                return width * depth;
            case TRAPEZOID:
                return ((front + back) / 2) * depth;
            case L_SHAPE:
                return (w1 * d1) + (w2 * d2);
            default:
                return 0;
        }
    }

    public double getPrice() {
        return type.getBasePrice();
    }

    public boolean isAvailable() {
        return available;
    }

    public boolean book() {
        if (!available) return false;
        available = false;
        return true;
    }

    public boolean cancel() {
        if (available) return false;
        available = true;
        return true;
    }

    public PlotType getType() {
        return type;
    }

    public String getPlotId() {
        return plotId;
    }

    @Override
    public String toString() {
        return plotId + " | " + type +
                " | Area: " + (int) getArea() +
                " su | PKR " + (long) getPrice() +
                " | " + (available ? "AVAILABLE" : "BOOKED");
    }
}
