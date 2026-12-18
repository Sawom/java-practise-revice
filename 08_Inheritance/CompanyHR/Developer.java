
public class Developer extends Employee {
    private double overtimeBonus;

    public Developer(String name, double baseSalary, double overtimeBonus){
        super(name, baseSalary);
        this.overtimeBonus = Math.max(0, overtimeBonus);
    }

    @Override
    public double calculateSalary(){
        return super.calculateSalary() + overtimeBonus;
    }

}
