public abstract class Room{
    protected double pricePerNight;
    protected String roomType;

    public Room(double pricePerNight, String roomType){
        this.pricePerNight = pricePerNight;
        this.roomType = roomType;
    }

    public abstract double calculatePrice(int nights);
    public String getRoomType(){
        return roomType;
    }
}