public class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary ){
        this.name = name;
        this.baseSalary = Math.max(0, baseSalary);
    }

    public String getName(){
        return name;
    }

    public double calculateSalary(){
        return baseSalary;
    }

}
