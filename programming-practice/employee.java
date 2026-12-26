public class Employee{
    private int id;
    private String cnic;
    private String name;

    public Employee(int id, String cnic, String name) {
        this.id = id;
        this.cnic = cnic;
        this.name = name;
    }
}

//getters and setters
public void displayInfo() {
    System.out.println("Employee ID: " + id);
    System.out.println("Employee CNIC: " + cnic);
    System.out.println("Employee Name: " + name);
}
public class ContractEmployee
            ectends Employee{
    private int numberOfDays;
    private double dailywage;
    public contractEmployee(int id, String cnic, String name, int numberOfDays, double dailywage) {
        super(id, cnic, name);
        this.numberOfDays = numberOfDays;
        this.dailywage = dailywage;
    }