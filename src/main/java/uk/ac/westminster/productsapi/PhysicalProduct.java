package uk.ac.westminster.productsapi;

// A PhysicalProduct IS-A Product because every shipped item is still a catalogue product with an id, a name and a price, and it can be stored in a List<Product>.
// A ShoppingCart would not pass this test: a cart has products inside it, so that relationship is HAS-A, not IS-A.

public class PhysicalProduct extends Product
        implements Discountable {

    private double weightKg;
    private String dimensions;
    private double discountedPrice;

    public PhysicalProduct() {
    }

    public PhysicalProduct(Long id, String name, double price,
                           double weightKg, String dimensions) {
        super(id, name, price);
        this.weightKg = weightKg;
        this.dimensions = dimensions;
        this.discountedPrice = price;
    }

    @Override
    public String getSummary() {
        return "Ships as " + getName() + ", weighing " + weightKg + " kg";
    }

    @Override
    public void applyDiscount(double rate) {
        double capped = Math.min(rate, 0.20);
        this.discountedPrice = getPrice() * (1 - capped);
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }
}
