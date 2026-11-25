public class Student {

// parameter no different polymorphism

    // void study(int i){
    //     System.out.println("student is doing study using mobile");


    // }

    // void study(){
    //     System.out.println("Student is doing study using laptop");
 
    // }

    // void study(int i ,int j){
    //     System.out.println("student is doing study using tab ");

    // }

// parameter type of different polymorphism

    // void study(int i){
    //     System.out.println(i);

    // }

    // void study(String name){
    //     System.out.println(name);

    // }

    // void study(int i,String name){
    //     System.out.println(i+" "+name);

    // }


// parameter sequence different polymorphism
    void study (int i,String name){
        System.out.println(i+" "+name);

    }

    void study(String name,int i){
        System.out.println(i+" "+name);

    }



    public static void main(String[] args) {
        Student s= new Student();
    // parameter no different polymorphism
        // s.study(10);
        // s.study();
        // s.study(10,20);

    // parameter type of different polymorphism
        // s.study(10);
        // s.study("aniket");
        // s.study(20,"rahul");
        
    // parameter sequence different polymorphism
    s.study(1,"aniket");
   
    s.study("rahul",2);
   



    }
    
}
