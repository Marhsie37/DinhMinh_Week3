import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class Food extends Product{
    private LocalDate expiryDate;

    public Food(String code, String name, double basePrice, LocalDate expiryDate){
        super(code,name,basePrice);
        this.expiryDate = expiryDate;
    }

    public boolean isNearExpiry() {
        LocalDate today = LocalDate.now();
        long daysUntilExpiry = ChronoUnit.DAYS.between(today, expiryDate);
        return daysUntilExpiry < 7;
    }

    public double getFinalPrice(){
        if (isNearExpiry()){
            return basePrice * 0.8;
        }
        return basePrice;
    }

    public String toString(){
        return name + " - Food - " + getFinalPrice();
    }
}