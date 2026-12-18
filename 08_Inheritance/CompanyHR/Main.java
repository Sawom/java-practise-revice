public class Main {
    public static void main(String[] args){
        Developer dev = new Developer("Sawom", 50000, 8000);
        System.out.println("Name: " + dev.getName());
        System.out.println("Total Salary: " + dev.calculateSalary());
    }
}
