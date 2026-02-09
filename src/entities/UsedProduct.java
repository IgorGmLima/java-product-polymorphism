package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public final class UsedProduct extends Product {
    
    private LocalDate manufactureDate;
    
    public final static DateTimeFormatter DATE_FMT
            = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    public UsedProduct() {
        super();
    }
    
    public UsedProduct(String name, Double price, LocalDate manufactureDate) {
        super(name, price);
        this.manufactureDate = manufactureDate;
    }
    
    @Override
    public final String priceTag() {
        return String.format(
                "%s (used) $ %.2f (Manufacture date: %s)",
                getName(), getPrice(), manufactureDate.format(DATE_FMT));
    }
    
    public LocalDate getManufactureDate() {
        return manufactureDate;
    }
    
    public void setManufactureDate(LocalDate manufactureDate) {
        this.manufactureDate = manufactureDate;
    }
    
}
