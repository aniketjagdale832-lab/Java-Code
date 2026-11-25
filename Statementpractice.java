

public class Statementpractice {
    public static void main(String[] args) {
         // 1) number is possitive or negative-------------------

        // Scanner sc= new Scanner(System.in);


        // System.out.println("Enter Any Number");

        // int num =sc.nextInt();

        // if(num>0){
        //     System.out.println("Number Possitive");

        // }
        // else{
        //     System.out.println("Number is Negative");
        // }


        // 2) check a person is eligible to vote or not

        // Scanner person = new Scanner(System.in);

        // System.out.println("Enter age For  person");
        // int age =person.nextInt();

        // if(age>18){
        //     System.out.println("Eligible for vote");

        // }else{
        //     System.out.println("Not Eligible for vote");
        // }



        // 3)check number is odd or even

        // Scanner sc = new Scanner (System.in);

        // System.out.println("Enter Any Number");

        // int num = sc.nextInt();

        // if(num %2==0){
        //     System.out.println(" Number is Even");

        // }
        // else{
        //     System.out.println("Number is Odd");
        // }

    //    4) find the largest of two number


    // Scanner sc= new Scanner(System.in);

    // System.out.println("Enter the First Number");
    // int num1=sc.nextInt();

    // System.out.println("Enter The Second Number");
    // int num2 =sc.nextInt();

    // if(num1>num2){
    //     System.out.println("First Number is Largest");

    // }else{
    //     System.out.println("Second Number is Largest");
    // }

    // 5) check the number is divisible by 5
    // Scanner sc =new Scanner(System.in);
    // System.out.println("Enter Any Number");

    // int num = sc.nextInt();

    // if(num%5==0){
    //     System.out.println("Divisible by 5");

    // }
    // else{
    //     System.out.println("Not Divisible by 5");
    // }

    //  6)mini project  for shopping application-----------------------------------------------------------------------

    // Scanner sc = new Scanner(System.in);

    // System.out.println("===========Croma Shoppping Application==========");

    // System.out.println("1.Laptop =50000");
    // System.out.println("2.Iphone =80000");
    // System.out.println("3.Tv =20000");
    // System.out.println("4.freeze =50000");

    // System.out.println("Enter your choice puchace any product(1-4)");

    // int choice =sc.nextInt();

    // String product="";
    // int qty =0;
    // double price =0;
    // double totalPrice=0;
    // double discount=0;
    // double finalPrice=0;
    // double i=0;
   

    // if(choice == 1){
    //     System.out.println("You Selected Laptop");
    //     product="Laptop";
    //     price=50000;
    //     System.out.println("How many quantity you want:");
    //      qty =sc.nextInt();

    //     totalPrice = price*qty;

    //     if(totalPrice>60000){
    //         System.out.println("Eligible for 5% discount:");
    //         discount = 5;
    //         i =totalPrice*0.05;
    //        finalPrice= totalPrice-i;


    //     }
    //     else{
    //         System.out.println("No Discount");
    //         discount=0;
    //         finalPrice +=totalPrice;
            

    //     }

    // }
    // if(choice == 2){
    //     System.out.println("You Selected Iphone");
    //     product ="Iphone";
    //     price=80000;
    //     System.out.println("How many quantity you want ");
    //     qty =sc.nextInt();
    //     totalPrice=price*qty;
    //     if(qty >1){
    //         System.out.println("Elegible for 10% discount");
    //         discount=10;
    //          i=totalPrice*0.10;
            
    //         finalPrice = totalPrice-i;

    //     }
    //     else{
    //         System.out.println("No Discount");
    //         discount=0;
    //         finalPrice += totalPrice; 
    //     }

    // }
    // if(choice==3){
    //     System.out.println("You selected Tv");
    //     product ="Tv";
    //     price=20000;
    //     System.out.println("How many quantity you want");
    //     qty =sc.nextInt();
    //     totalPrice = qty*price;
    //     finalPrice+=totalPrice;
    // }
    // if(choice == 4){
    //     System.out.println("You Selected Freeze");
    //     product = "Freeze";
    //     price=50000;
    //     System.out.println("How many quantity you want");
    //     qty =sc.nextInt();
    //     totalPrice=qty*price;
    //     if(totalPrice>90000){
    //         System.out.println("Eligible for discount");
    //         discount=5;
    //         i=totalPrice*0.05;
    //         finalPrice =totalPrice-i;
    //     }
    //     else{
    //         System.out.println("No Discount");
    //         discount =0;
    //         finalPrice +=totalPrice;
    //     }
    // }
    // System.out.println("==============Recipt===============");
    // System.out.println("product Name  :"+product);
    // System.out.println("Qty           :"+qty);
    // System.out.println("Total Price   :"+totalPrice);
    // System.out.println("Discount      :"+discount+ "%");
    // System.out.println("Total Discount:"+i);
    // System.out.println("Final Price   :"+finalPrice);
   
        

    // Atm applicatin--------------------------------------------
    // Scanner sc=new Scanner(System.in);
    // System.out.println("======Welcome To ATM=====");
    // System.out.println("Enetr your PIN");
    // int pin=sc.nextInt();
    // double balance =20000;
   
    // // double finalBalance=0;
    // if(pin==1234){
    //     System.out.println("Login is Successful...!!\n");

    //     System.out.println("1:Check Balance");
    //     System.out.println("2:Deposit");
    //     System.out.println("3:Withdraw");
    //     System.out.println("4:Exit");

    //     System.out.println("Enter Your Choice:");
    //     int choice=sc.nextInt();
    //     if(choice == 1){
          
    //         System.out.println("Your Balance is:"+balance);

    //     }
    //     else if(choice==2){
    //          System.out.println("Enter Deposit amount");
    //         double amount =sc.nextDouble();
    //         if(amount>0){
           
    //         balance += amount;
    //         System.out.println("Final balance:"+balance);

    //         }else{
    //             System.out.println("invalid Deposit Amount");
    //         }
            
            

    //     }
    //     else if(choice ==3){
    //         System.out.println("Enetr withdraw amount:");
    //         double withdraw = sc.nextDouble();
    //         if(withdraw>0){
    //             if(withdraw<balance){
            
    //             System.out.println("Collect your Cash");
    //              balance-=withdraw;
    //             System.out.println("Remaining Balance:"+balance);
    //         }else{
    //             System.out.println("Insufficient Balance");
    //         }
            
    //         }else{
    //             System.out.println("Invalid withdraw amount");
    //         }
            
    //     }
    //     else if(choice==4){
    //         System.out.println("Thank You For Using ATM");
           
    //     }else{
    //         System.out.println("Invalid Choice");
    //     }
    // }else{
    //     System.out.println("Wrong Your PIN");
    // }
    

    //main

    }
}
