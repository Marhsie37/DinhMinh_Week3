    public class Main {
    public static void main(String[] args){
        Animal a = new Dog();
        //Cat c = (Cat) a; //loi vi doi tuong thuc te la Dog khong the ep thanh Cat
        if (a instanceof Cat) {
            Cat c = (Cat) a;
            c.makeSound();
        } else {
            System.out.println("Đay khong phai la Meo!");
        }
    }
}
