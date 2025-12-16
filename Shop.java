public class Shop {

    private String id;
    private boolean available = true;

    public Shop(int number) {
        id = "SHOP-" + String.format("%02d", number);
    }

    public boolean isAvailable() {
        return available;
    }

    public void book() {
        available = false;
    }

    @Override
    public String toString() {
        return id + " | PKR 3,000,000 | " +
                (available ? "VACANT" : "BOOKED");
    }
}
