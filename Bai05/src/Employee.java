
abstract class Employee{
    protected String name;
    protected String id;
    protected String dob;

    public Employee(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }
    public abstract double calculateSalary();
    public abstract String getEmployeeType();
    public String tostring(){
        return name + " - " + getEmployeeType() + " - " + calculateSalary();
    }
}