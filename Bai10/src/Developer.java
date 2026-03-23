class Developer extends Employee{
    private int overtimeHours;
    public Developer(String name, double baseSalary, int overtimeHours){
        super(name,baseSalary);
        this.overtimeHours = overtimeHours;
    }
    public int getOvertimeHours() {
        return overtimeHours;
    }
    
    public void setOvertimeHours(int overtimeHours) {
        this.overtimeHours = overtimeHours;
    }
    public double calculateBonus(){
        return super.calculateBonus() * 0.1 + (overtimeHours * 200000);
    }
}