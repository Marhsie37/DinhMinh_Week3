class DroneRobot extends Robot implements Flyable,GPS,ElectronicDevice{
    public DroneRobot(int id, String modelName){
        super(id,modelName);
    }

    public void performMainTask(){
        System.out.println(getModelName() + " performing main task");
    }
    public void fly(){
        System.out.println(getModelName() + " flying");

    }
    public void getCoordinates(){
        System.out.println(getModelName() + " getting coordinates");

    }
    public void turnOn() {
        System.out.println(getModelName() + " turning on");
    }
}