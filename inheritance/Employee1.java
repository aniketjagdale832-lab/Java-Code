public class Employee1 extends Employee {




    double empSalary;
    String empWork;


    Employee1( double empSalary, String empWork,int empId,String empName,int empAge){


        super(empId,empName,empAge);
        this.empSalary=empSalary;
        this.empWork=empWork;

    }

    // void empData1(double empSalary, String empWork , int empId, String empName, int empAge){

    //     this.empSalary=empSalary;
    //     this.empWork=empWork;
    //     super.empData(empId,empName,empAge);
    //     super.empId=empId;
    //     super.empName=empName;
    //     super.empAge=empAge;

    // }


    void showEmpData1(){

        showEmpData();
        System.out.println("Emp Salary:"+empSalary);
        System.out.println("Emp Work:"+empWork);
    }


    
}
