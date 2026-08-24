package oops.basics.pillars.Encapsulation;

public class Employee {
    private String empName;
    private int empId;

    Employee(String empName ,int empId){
        this.empName = empName;
        this.empId = empId;
    }

    void printdeatails(){
        System.out.println("Employee Name: " + this.empName);
        System.out.println("Employee ID: " + this.empId);
    }
}

class Drivercode{
    public static void main(String[] args) {
        Employee emp1 = new Employee("Jeevan", 18);
        emp1.printdeatails();
    }

}




