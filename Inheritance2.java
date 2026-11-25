public class Inheritance2 extends Inheritance{



    void javadeveloper(){
        System.out.println("Java developer");
    }
    void work(){
        super.work();
        System.out.println("work is javadeveloper");
    }
    public static void main(String[] args) {
        
       Inheritance2 j= new Inheritance2();
        j.employeeId = 101;
        j.employeeName = "Aniket";
        j.employeeage = 20;
        j.javadeveloper();
        j.work();
        j.eat();

        System.out.println("Employee Id:"+j.employeeId);
        System.out.println("Employee Name:"+j.employeeName);
        System.out.println("Employeee Age:"+j.employeeage);

    }
}
    

