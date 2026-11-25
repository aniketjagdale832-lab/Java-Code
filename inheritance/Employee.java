public class Employee {


    int empId;
    String empName;
    int empAge;

    Employee(int empId,String empName, int empAge) {

        this.empId=empId;
        this.empName=empName;
        this.empAge=empAge;


    }

    



    // void empData(int empId, String empName, int empAge){

    //     this.empId=empId;
    //     this.empName=empName;
    //     this.empAge=empAge;

    // }

    void showEmpData(){

        System.out.println("emp Id:"+empId);
        System.out.println("emp Name:"+empName);
        System.out.println("emp age:"+empAge);
    }
    
}
