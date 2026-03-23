public class Main{
    public static void main(String[] args){
        Manager m = new Manager("Minh");
    }
}

//Lý do: Khi một lớp con được khởi tạo, constructor của nó phải gọi constructor của lớp cha (Person) trước. Nếu lớp cha không có constructor mặc định (không tham số), lớp con phải gọi tường minh constructor của lớp cha bằng super