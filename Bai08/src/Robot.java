abstract class Robot{
    private int id;
    private String modelName;
    private int batteryLevel;

    public Robot(int id, String modelName){
        this.id = id;
        this.modelName = modelName;
        this.batteryLevel = 100;
    }

    public void changeBattery(){
        this.batteryLevel = 100;
        System.out.println("Fully charged battery");
    }

    public final void showIdentity(){
        System.out.println("ID: " + id + " - Model - " + modelName);
    }

    public String getModelName(){
        return modelName;
    }

    public abstract void performMainTask();
}