public class VIPRoom extends Room{
    private static final double VIP_PRICE = 2000000;

    public VIPRoom(){
        super(VIP_PRICE,"VIP");

    }

    public double calculatePrice(int nights){
        return pricePerNight * nights;
    }
}