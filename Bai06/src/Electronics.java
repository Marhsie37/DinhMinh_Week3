public class Electronics extends Product{
    private double warrantyFee;
    public Electronics(String code, String name, double basePrice, double warrantyFee){
        super(code,name,basePrice);
        this.warrantyFee = warrantyFee;
    }
    public double getFinalPrice(){
        double vat = basePrice * 0.1;
        return basePrice + vat + warrantyFee;
    }
    public String toString(){
        return name + " - Electronics - " + getFinalPrice(); 
    }
}