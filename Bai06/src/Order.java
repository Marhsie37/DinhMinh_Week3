import java.util.ArrayList;
import java.util.List;

public class Order{
    private List<Product> products;
    public Order(){
        products = new ArrayList<>();
    }
    public void addProduct(Product product){
        products.add(product);
    }

    public double calculateTotal(){
        double total = 0;
        for (Product p : products){
            total += p.getFinalPrice();
        }
        return total;
    }
    public void printOrder(){
        for (Product p : products){
            System.out.println(p.toString());
        }
        System.out.println("Total = " + calculateTotal() );
    }
}