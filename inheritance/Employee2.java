public class Employee2 extends Employee1{



    int empExperience;

    Employee2( int empExperience ,double empSalary, String empWork ,int empId,String empName, int empAge) {

        super(empSalary,empWork,empId,empName,empAge);
       
        this.empExperience=empExperience;
        showempData2();
        
    }


    



    // use method----------------------------------------------
    // void empData2(int empExperience , double empSalary,String empWork,int empId, String empName, int empAge){
       
    //     this.empExperience=empExperience;
    //     super.empData1(empSalary,empWork,empId,empName,empAge);
    //     super.empSalary=empSalary;
    //     super.empWork=empWork;
    //     super.empId=empId;
    //     super.empName=empName;
    //     super.empAge=empAge;

    // }

    void showempData2(){
        showEmpData1();
        System.out.println("Emp Experience :"+empExperience);
    }



    public static void main(String[] args) {
        

    //    Employee2 e = new Employee2(2,20000,"software Testing",1,"aniket",20);
    //    System.out.println(e);
          new Employee2(2,20000,"software Testing",1,"aniket",21);








        // e.empData2(2,40000.0,"software testing",1,"aniket",20);
        // e.empData1(30000.00,"Software Testing");
        // e.empData(1,"aniket" ,20);
        // e.showEmpData();
        // e.showEmpData1();
        // e.showempData2();
    }
    
}
