class Tester extends Employee{
    private int bugsFound;
    public Tester(String name, double baseSalary, int bugsFound){
        super(name,baseSalary);
        this.bugsFound = bugsFound;
    }
    public int getBugsFound() {
        return bugsFound;
    }
    
    public void setBugsFound(int bugsFound) {
        this.bugsFound = bugsFound;
    }

    public double calculateBonus(){
        return super.calculateBonus() + (bugsFound * 50000);
    }
}