public class CornerPlot extends Plot {

    public CornerPlot(int street, int number, PlotType type) {
        super(street, number, type, ShapeType.L_SHAPE);

        // dual frontage
        w1 = 30; d1 = 40;
        w2 = 20; d2 = 25;
    }

    @Override
    public double getPrice() {
        return super.getPrice() * 1.08; // +8%
    }

    @Override
    public String toString() {
        return super.toString() + " (CORNER)";
    }
}
