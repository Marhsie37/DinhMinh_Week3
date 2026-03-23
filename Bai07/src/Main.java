import java.util.Scanner;
public class Main {
    
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String roomType = scanner.next();
        int nights = scanner.nextInt();
        Room room = createRoom(roomType);
        double totalPrice = room.calculatePrice(nights);
        System.out.println((int) totalPrice);
        scanner.close();
    }
    

    private static Room createRoom(String roomType){
        switch(roomType.toUpperCase()){
            case "S":
                return new StandardRoom();
            case "V":
                return new VIPRoom();
            default:
                throw new IllegalArgumentException("Loại phòng không hợp lệ: " + roomType);
        }
    }
    
}
