class AmphibiousRobot extends Robot implements Flyable, Swimmable, GPS {
    public AmphibiousRobot(int id, String modelName){
        super(id,modelName);
    }
    public void performMainTask(){
        System.out.println(getModelName() + " performing main task");
    }
    public void fly() {
        System.out.println(getModelName() + " flying");
    }
    
    
    public void swim() {
        System.out.println(getModelName() + " swimming");
    }
    
    public void getCoordinates() {
        System.out.println(getModelName() + " getting coordinates");
    }
}
