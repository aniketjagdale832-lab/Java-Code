package Collection;

import java.util.ArrayList;

public class ArrayListDemo2 {


    public static void main(String[] args) {
        
       

        // Student s1 = new Student( 1,"Aniket","pune");
        // s1.setId(1);
        // s1.setName("Aniket");
        // s1.setAddress("pune");

        // Student s2 = new Student(2,"Sagar","Mumbai");
        // s2.setId(2);
        // s2.setName("sagar");
        // s2.setAddress("pune");

        // Student s3 = new Student(3,"Rahul","pune");
        // s3.setId(3);
        // s3.setName("Rahul");
        // s3.setAddress("pune");


        ArrayList<Student> al = new ArrayList<Student>();
        // al.add(s1);
        // al.add(s2);
        // al.add(s3);

        // direct access=====================================
        al.add(new Student( 1,"Aniket","pune"));
        al.add(new Student(2,"Sagar","Mumbai"));
        al.add(new Student(3,"Rahul","pune"));

        // using getter - setter method=====================

        for (Student s:al){
            System.out.println("Id      :"+s.getId());
            System.out.println("Name    :"+s.getName());
            System.out.println("Address :"+s.getAddress());
            System.out.println("=========================");
        }

        // using toString method==========================

        // for(int i=0;i<al.size();i++){
        //     System.out.println(al.get(i));
        // }
    }
    
}
