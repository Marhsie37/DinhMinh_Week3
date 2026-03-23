public class StandardRoom extends Room{
    private static final double STANDARD_PRICE = 500000;
    private static final double DISCOUNT_RATE = 0.05; 
    private static final int DISCOUNT_THRESHOLD = 3;

    public StandardRoom(){
        super(STANDARD_PRICE,"Standard");
    }

    public double calculatePrice(int nights){
        double total = pricePerNight * nights;
        if (nights > DISCOUNT_THRESHOLD){
            total = total * (1 - DISCOUNT_RATE);
        }
        return total;
    }
}