public class CommercialMarket {

    private Shop[] shops;
    private int size;

    public CommercialMarket(int count) {
        shops = new Shop[count];
        size = count;
        for (int i = 0; i < count; i++) {
            shops[i] = new Shop(i + 1);
        }
    }

    public Shop[] getVacantShops() {
        int count = 0;
        for (Shop s : shops)
            if (s.isAvailable()) count++;

        Shop[] result = new Shop[count];
        int idx = 0;
        for (Shop s : shops)
            if (s.isAvailable()) result[idx++] = s;

        return result;
    }

    public String summary() {
        return "Market Shops: " + size;
    }
}
