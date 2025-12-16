public class CityDemo {
    public static void main(String[] args) {

        CityHousing lahore = new CityHousing();

        System.out.println("Booking 3-007 in LDA Avenue 1 Block A");
        System.out.println(lahore.bookPlot("LDA Avenue 1", "A", "3-007"));

        System.out.println("Booking again (should fail):");
        System.out.println(lahore.bookPlot("LDA Avenue 1", "A", "3-007"));

        System.out.println("Cancelling:");
        System.out.println(lahore.cancelPlot("LDA Avenue 1", "A", "3-007"));

        System.out.println("\nFirst available 1 Kanal Corner:");
        System.out.println(lahore.findFirstCornerKanal());
    }
}
