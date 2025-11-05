package Encapsulation;

public class EncapsulationDemo {
    public static void main(String[] args) {

        Employee employee = new Employee(10, "Mikey", "Cinematography", 100000);

        System.out.println("Employee Id : " + employee.getEmployeeId());
        System.out.println(); 
        employee.setEmployeeId(19);
        System.out.println("Employee Id : " + employee.getEmployeeId());
        System.out.println("Employee Name : " + employee.getEmployeeName());
        System.out.println("Department : " + employee.getDepartment());
        System.out.println("Salary : " + employee.getSalary());

    }
}
