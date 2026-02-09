package entities;

public final class ImportedProduct extends Product {

    private Double customsFee;

    public ImportedProduct() {
        super();
    }

    public ImportedProduct(String name, Double price, Double customsFee) {
        super(name, price);
        this.customsFee = customsFee;
    }

    @Override
    public final String priceTag() {
        return String.format(
                "%s $ %.2f (Customs fee: $ %.2f)",
                getName(), totalPrice(), customsFee);
    }

    public Double totalPrice() {
        return getPrice() + customsFee;
    }

    public Double getCustomsFee() {
        return customsFee;
    }

    public void setCustomsFee(Double customsFee) {
        this.customsFee = customsFee;
    }

}
