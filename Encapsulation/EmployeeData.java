package Encapsulation;

public class EmployeeData {

    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.setEid(1);
        System.out.println("Employee Id:"+employee.getEid());
        employee.setEname("Aniket");
        System.out.println("Employee Name:"+employee.getEname());
        employee.setEemail("aniket@gmail.com");
        System.out.println("Employee Email:"+employee.getEemail());
        employee.setEsalary(30000);
        System.out.println("Employee Salary:"+employee.getEsalary());
    }
    
}
