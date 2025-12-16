public class Block {

    private String name;
    Plot[][] plots; // package access for CityHousing cancel
    private Park[] parks;
    private int parkSize;
    private CommercialMarket market;

    public Block(String name) {
        this.name = name;

        int[] lengths = {10, 11, 12, 13, 14};
        plots = new Plot[5][];

        for (int i = 0; i < 5; i++) {
            plots[i] = new Plot[lengths[i]];

            PlotType type;
            ShapeType shape;

            if (i == 0) { type = PlotType.RES_5_MARLA; shape = ShapeType.RECTANGLE; }
            else if (i == 1) { type = PlotType.RES_10_MARLA; shape = ShapeType.RECTANGLE; }
            else if (i == 2) { type = PlotType.RES_1_KANAL; shape = ShapeType.TRAPEZOID; }
            else if (i == 3) { type = PlotType.COMM_SHOP; shape = ShapeType.RECTANGLE; }
            else { type = PlotType.COMM_OFFICE; shape = ShapeType.RECTANGLE; }

            for (int j = 0; j < lengths[i]; j++) {
                if ((j + 1) % 5 == 0)
                    plots[i][j] = new Plot(i + 1, j + 1, PlotType.PARKING, ShapeType.RECTANGLE);
                else if (i < 3 && (j + 1) % 4 == 0)
                    plots[i][j] = new CornerPlot(i + 1, j + 1, type);
                else
                    plots[i][j] = new Plot(i + 1, j + 1, type, shape);
            }
        }

        parks = new Park[2];
        parks[0] = new Park("Central Park", 100, 80);
        parks[1] = new Park("Kids Park", 60, 40);
        parkSize = 2;

        market = new CommercialMarket(15);
    }

    public String getName() {
        return name;
    }

    public boolean bookPlot(String id) {
        for (Plot[] row : plots)
            for (Plot p : row)
                if (p.getPlotId().equals(id))
                    return p.book();
        return false;
    }

    public Plot findFirstCornerKanal() {
        for (Plot[] row : plots)
            for (Plot p : row)
                if (p instanceof CornerPlot &&
                        p.getType() == PlotType.RES_1_KANAL &&
                        p.isAvailable())
                    return p;
        return null;
    }

    public void displayLayout() {
        System.out.println("Block " + name);
        for (Plot[] row : plots) {
            for (Plot p : row)
                System.out.print(p.isAvailable() ? "[A]" : "[X]");
            System.out.println();
        }
    }

    @Override
    public String toString() {
        return name;
    }
}
