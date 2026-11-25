



public class NastedLoop {
    public static void main(String[] args) {
        // for(int i=1;i<=4;i++){
        //     for(int j=1;j<=4;j++){

        //         if(i==3){
        //             System.out.print("$");
        //         }else if (i==4) {
        //             System.out.print ("#");
                    
        //         }
        //         else{
        //              System.out.print("*");

        //         }
               

        //     }
        //     System.out.println();
        // }

        for(int i=1;i<=5;i++){
            for(int j=1;j<=5;j++){
                if(i==3 && j == 3 || i==5 && j==4 || i==2 && j==3 || i==4 && j==4){
                    System.out.print("A");
                }else{
                    System.out.print("*");
                }

            }
            System.out.println();
        }

        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=5;j++){

        //         if(j%2==0){
        //             System.out.print("2"+" ");
        //         }else if (i==4) {
        //              System.out.print ("#"+" ");
                    
        //         }
        //         else{
        //              System.out.print("1"+" ");

        //         }
               

        //     }
        //     System.out.println();
        // }

        // for(int i=1;i<=4;i++){
        //     for(int j=1;j<=4;j++){

        //         System.out.print(j+" ");

        //     }
        //     System.out.println();
        // // }
        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=5;j++){
        //         System.out.print(2*j-1+" ");
        //     }
        //     System.out.println();
        // }

        // for(int i=1 ,k=1;i<=3;i++){
        //     for(int j=1;j<=5;j++){
        //         System.out.print(k+" ");
        //         k++;
        //     }
        //     System.out.println();
        // }

        // character print------------------------------------------------------------

        // for(char i='A';i<='E';i++){
        //     for(int j=0;j<=5;j++){
        //         System.out.print(i+" ");
        //     }
        //     System.out.println();

        // }
        // for(int i=1;i<=5;i++){
        //     for(int j=65;j<=69;j++){
        //         System.out.print( (char) j+" ");
        //     }
        //     System.out.println();

        // }


        // for( int j=1;j<=5;j++){
        //     for(char i='E';i>='A';i--){
        //         System.out.print(i+" ");
        //     }
        //     System.out.println();

        // }

        
        //     for(char i='E';i>='A';i--){
        //         for( int j=1;j<=5;j++){
        //         System.out.print(i+" ");
        //     }
        //     System.out.println();

        // }


        // while loop-------------------------------------------------------------
        // Scanner p=new Scanner(System.in);
        // System.out.println("Enter your pin");
        // int pin=p.nextInt();
        // while (true) { 
        //     if(pin==1212){
        //         System.out.println("Pin verified success");
        //         break;


        //     }else{
        //         System.out.println("pin is incorrect...Try again");
        //         pin=p.nextInt();
        //     }
            
        // }
        // boolean  x=true;

        // int num =1;
        // while(x){
        //     System.out.println("Aniket");
        //     num++;

        //     if(num==10){
        //         x=false;
        //     }
        // }


        // while(true){
        //     System.out.println("hello");
        // }

        // even no--------------------------
        // int i=1;
        // while(i<=100){
        //     if(i%2==0){
        //         System.out.println("Even no:"+i);
        //     }
        //     i++;
        // }
        
        // odd no---------------------
        // int i=1;
        //  while(i<=100){
        //     if(i%2!=0){
        //         System.out.println("Odd no:"+i);
                

        //     }
        //     i++;
           
        // }

        // odd no sum 1 to 100

        // int i=1 ,sum=0;
        // while(i<=100){
        //     if(i%2 !=0){
        //         sum+=i;
        //     }
        //     i++;
        // }
        // System.out.println("sum:"+sum);

        // even no of sum-----------
        // int i=1 ,sum=0;
        // while(i<=100){
        //     if(i %2 == 0){
        //         sum+=i;
        //     }
        //     i++;
        // }
        // System.out.println("sum:"+sum);


        // multiplication table----------------

        // Scanner t= new Scanner(System.in);
        // System.out.println("Enter any Number");
        // int num =t.nextInt();
        // if(num<=0){
        //     System.out.println("invalid number");
        // }
        // else{
        //     int i=1;
        //     while(i<=10){
        //         System.out.println(num+" * "+i +" = "+num*i);
        //         i++;
        //     }
        // }

        // nested  while loop

        // int i=1;
        // while(i<=3){
        //             System.out.println("aniket");
                
        //             i++;
        //         int j=1;
        //         while(j<=5){
        //             System.out.println("jagdale");
        //             j++;
        //         }
        //     }

        // banking appliction------------------
        // 1.deposit
        // 2.withdraw
        // 3.check balance
        // 4.Exite
        // double bankBalance=2000;
        // Scanner bank=new Scanner(System.in);
        // int attempts =3;
        // while (attempts>0){
        //     System.out.println("Enter your pin");
        //     int pin=bank.nextInt();
        //     if(pin==8788){

        //     while (true) { 
        //     System.out.println("1.Diposit");
        //      System.out.println("2.Withdraw");
        //       System.out.println("3.Check Nalance");
        //        System.out.println("4.Exit");

        //        System.out.println("Enter your choice");
        //        int choice=bank.nextInt();
        //        if(choice == 1){
        //         System.out.println("Enter Diposit amount");
        //         double  amount=bank.nextDouble();
        //         if(amount>0){
        //             bankBalance+=amount;
        //             System.out.println("diposit successfull........after bankBalance:"+bankBalance);

        //         }
        //         else{
        //             System.out.println("invalide amount");
        //         }

        //        }
        //        else if(choice == 2){
        //         System.out.println("Enter Withdraw amount");
        //         double amount=bank.nextDouble();
        //         if(amount>0){
        //             if(amount<=bankBalance){
        //                 bankBalance-=amount;
        //                 System.out.println("your withdraw successfull...");

        //             }else{
        //                 System.out.println("Insufficient Bank Balance");
        //             }
                    
        //         }else{
        //             System.out.println("Invalid amount");
        //         }
        //        }
        //        else if(choice==3){
        //         System.out.println("Your Bank Balance:"+bankBalance);
        //        }else if(choice==4){
        //         System.out.println("Thank You visit again");
        //         break;
        //        }

            
        // }
        // break;
        

        //  }else{
        //     attempts--;
        //     System.out.println("Incorrect Pin Left attempts:"+attempts);
            

        // }
       
        // }


        // Sopping aoolication===========================

        // Scanner sc= new Scanner(System.in);
       
        // while(true){
        //     System.out.println("1.Laptop");
        //     System.out.println("2.Mobile");
        //     System.out.println("3.Charger");

        //     System.out.println("Enter your choice");
        //     int choice=sc.nextInt();
        //     double price=0;
        //     String product ="";
        //     double totalPrice=0;
        //     double discount=0;
        //     int qty=0;
        //     double d=0;
        //     double finalPrice=0;
        //     if (choice == 1) {
        //         System.out.println("Your selected Laptop");
        //         product="Laptop";
        //         price=50000;
        //         System.out.println("HOw many quantity you want");
        //         qty =sc.nextInt();
        //         totalPrice=price*qty;
        //         if(qty>1){
        //             System.out.println("You Are Ellegible For Discount");
        //             discount=5;
        //             d=totalPrice*0.05;
        //             finalPrice=totalPrice-d;
        //         } else{
        //     System.out.println("No Discount");
        //     discount=0;
        //     finalPrice +=totalPrice;
            

        // }


                
        //     }
        //     System.out.println("===============Recipt=========");
        //     System.out.println("product      :"+product);
        //     System.out.println("Price        :"+price);
        //     System.out.println("qty          :"+qty);
        //     System.out.println("TotalPrice   :"+totalPrice);
        //     System.out.println("discount     :"+discount+"%");
        //     System.out.println("Discount     :"+d);
        //     System.out.println("Final Price  :"+finalPrice);



        // }
       
       
       






    }
}
