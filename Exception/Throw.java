// package Exception;

// import java.util.Scanner;

// public class Throw {
//     void check(){
//         Scanner sc= new Scanner(System.in);
//         System.out.println("Enter Age");
//         int age =sc.nextInt();
//         if(age<18){
//             throw new AgeNotValidException("Age is not Eligible");
//         }else{
//             System.out.println("Eligible for vote");
//         }

//     }
    
//     public static void main(String[] args) {
//         Throw t=new Throw();
//         try{
//              t.check();

//         }catch(AgeNotValidException a){
//             System.out.println(a.getMessage());
//         }
       
        
//     }
// }
