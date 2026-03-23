abstract class Product{
    protected String code;
    protected String name;
    protected double basePrice;

    public Product(String code, String name, double basePrice){
        this.code = code;
        this.name = name;
        this.basePrice = basePrice;
    }

    public abstract double getFinalPrice();
    public String getName(){
        return name;
    }
}