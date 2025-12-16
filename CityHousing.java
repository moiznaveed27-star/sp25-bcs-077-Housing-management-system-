public class CityHousing {

    private HousingSociety[] societies;
    private int size;

    public CityHousing() {
        societies = new HousingSociety[2];
        societies[0] = new HousingSociety("LDA Avenue 1");
        societies[1] = new HousingSociety("LDA Avenue 2");
        size = 2;
    }

    public boolean bookPlot(String society, String block, String plotId) {
        for (HousingSociety s : societies)
            if (s.getName().equals(society)) {
                Block b = s.getBlock(block);
                if (b != null)
                    return b.bookPlot(plotId);
            }
        return false;
    }

    public boolean cancelPlot(String society, String block, String plotId) {
        for (HousingSociety s : societies)
            if (s.getName().equals(society)) {
                Block b = s.getBlock(block);
                if (b != null)
                    for (Plot[] row : b.plots)
                        for (Plot p : row)
                            if (p.getPlotId().equals(plotId))
                                return p.cancel();
            }
        return false;
    }

    public String findFirstCornerKanal() {
        for (HousingSociety s : societies)
            for (Block b : s.getBlocks()) {
                Plot p = b.findFirstCornerKanal();
                if (p != null)
                    return s.getName() + " > Block " + b +
                            " > " + p;
            }
        return "Not Found";
    }
}
