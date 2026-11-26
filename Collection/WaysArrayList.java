package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WaysArrayList {
    
    public static void main(String[] args) {
        

        // 1 using ArrayList========================================
        // ArrayList<Integer> al = new ArrayList<Integer>();
        // al.add(10);
        // al.add(20);
        // al.add(30);
        // System.out.println(al);

        ArrayList<Student> al = new ArrayList<Student>(Arrays.asList(
            new Student(1,"Aniket","Pune"),
            new Student(2,"Rahul","Mumbai")
        ));

        System.out.println(al);

        // 2 using List==========================================
        // List<Integer>  numbers = new ArrayList<Integer>();
        // numbers.add(10);
        // numbers.add(10);
        // numbers.add(10);
        // System.out.println(numbers);

        // 3 using Arrays.asList()===========================================

        // List<Integer> list =Arrays.asList(1,2,3,4,5);
        // System.out.println(list);

        // List<String> list = Arrays.asList("Aniket","Rahul","Sagar");
        // System.out.println(list);

        // List<Student> st=Arrays.asList(new Student (1,"Aniket","pune"),
        // new Student(2,"Swami","Mumbai"));

        // System.out.println(st);

        // 4 List.of()============================================

        List<Student> st =List.of(
            new Student(1,"SAgar","Pune"),
            new Student(2,"Vishal","Pune")); 
            System.out.println(st);




    }

}
