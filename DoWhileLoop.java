
// import java.util.Scanner;

// public class DoWhileLoop {
//     public static void main(String[] args) {
        
//         // syx do while loop========== 
//         // int i=0;
//         // do { 
//         //     System.out.println("Hello Aniket");
//         //     i++;
//         // } while (i<=5);


//         Scanner sc=new Scanner(System.in);
//         double bankBalnce=5000.00;
//         double amount=0;
//         int choice =0;
//         int attempts =3;
//         boolean x= false;
//         do{
//             System.out.println("Enter your Pin...");
//             int pin =sc.nextInt();

//             if(pin ==8788){

//         do { 
//             System.out.println("1.Deposit");
//             System.out.println("2.withdraw");
//             System.out.println("3.Check Balance");
//             System.out.println("4. Exit");

//             System.out.println("Enter your Choice");
//              choice = sc.nextInt();

//             if(choice == 1){

//                 System.out.println("Enter Your Deposit Amount");
//                 amount =sc.nextDouble();
//                 if(amount>0){
//                 bankBalnce+=amount;
//                 System.out.println("deposit successfull ...After diposit Bank Balance :"+bankBalnce);
//                 }else{
//                     System.out.println("Invalid Amount");

//                 }



//             }else if(choice == 2){
//                 System.out.println("Enter Your Withdraw Amount");
//                 amount =sc.nextDouble();
//                 if(amount>0){
//                     if(amount <bankBalnce){
//                         bankBalnce-=amount;
//                         System.out.println("withdraw successfull...After Withdrw Bank Banlace :"+bankBalnce);

//                     }else{
//                         System.out.println("Insufficient Balance");
//                     }
//                 }else{
//                     System.out.println("Invalid Amount");
//                 }
//             }
//             else if (choice==3){
//                 System.out.println("your bank Balance :"+bankBalnce);
                
//             }
//             else if(choice ==4){
//                 System.out.println("Thank for visit Agian");
//                 x=true;
//             }
            
//         } while (choice!=4);
//     }else{
//         attempts--;
//         System.out.println("Incorrect pin... Attempts left :"+attempts);
//         if(attempts ==0){
//             System.out.println("Account is block After 24 Horse...!");
//         }

//     }
//     if(x== true){
//         break;
//     }
    
//     }while(attempts>0);







//     }
    
// }
