public class Main {
    public static void main(String[] args){
        MathUtils m = new AdvancedMath();
        System.out.println(m.sum(5,5));
        //System.out.println(m.sum(5.5,5.5));
        //lop cha khong co phuong thuc sum(double) phuong thuc sum double chi ton tai trong lop advancedmath la overloading ma bien m thuoc kieu MathUtils, phai ep kieu (AdvancedMath) m
    }
}
