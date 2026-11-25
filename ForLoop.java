


public class ForLoop {
    public static void main(String[] args) {
        
        // for(int i=2; i<=50;i++){
        //     int count =0;
        //     for(int j=1;j<=i;j++){
        //         if(i%j==0){
        //             count++;
        //         }
        //     }
        //     if(count==2){
        //         System.out.println(i);
        //     }
        // }

        // int n=5;
        // int fact=1;
        // for (int i=1;i<=n;i++){
        //     fact=fact*i;
        // }
        // System.out.println(fact);

        // Scanner sc= new Scanner(System.in);
        // System.out.println("Enter any number");
        // int n=sc.nextInt();
        // int fact=1;
        // for(int i=1;i<=n;i++){
        //     fact=fact*i;

        // }
        
        // System.out.println("factorial of number: "+fact);

        // Scanner sc= new Scanner(System.in);
        // System.out.println("Enter any number");
        // int num=sc.nextInt();
        // int reverse=0;


        // while(num !=0){
        //     int digit=num%10;
        //     reverse = reverse*10+digit;
        //     num=num/10;
                

        // }
        // System.out.println("revrse number :"+reverse);

        // Scanner sc= new Scanner(System.in);
        // System.out.println("Enter any number");
        // int num=sc.nextInt();
        // int a=0;
        // int b=1;

        // for(int i=1;i<=num;i++){
        //     System.out.println(a);
        //     int c=a+b;
        //     a=b;
        //     b=c;
        // }

        // Scanner sc= new Scanner(System.in);
        // System.out.println("Enter any number");
        // int num=sc.nextInt();
        // int original=num;
        // int sum=0;
        // while(num !=0){
        //     int digit =num%10;
        //     sum=sum+(digit*digit*digit);
        //     num =num/10;
        // }
        // System.out.println(sum);
        // if(original==sum){
        //     System.out.println("Armstrong number");

        // }else{
        //     System.out.println("Not Armstrong number");
        // }

    //     int n =154;
    //     int orginal=n;
    //     int sum1=0;
    //    while(n !=0){
    //     int digit=n%10;
    //     sum1+=(digit*digit*digit);
    //     n = n/10;
    //    }
    //    System.out.println(sum1);
    //    if(orginal==sum1){
    //     System.out.println("armstrong number");
    //    }else{
    //     System.out.println("not armstrong number");
    //    }


    //    for (int i=1;i<=1000;i++){

    //     int n=i;
    //     int tn=0;

    //     while( n >0){
    //         int digit = n%10;
    //         tn= tn+(digit*digit*digit);
    //         n =n/10;
    //     }
    //     if(tn==i){
    //         System.out.println(i);
    //     }


    //    }



// prime number 1 to 100
    for (int i=1;i<=100;i++){

        int num =0;

        for(int n=1;n<=i;n++){
            if(i%n==0){
                num++;

            }
        }
         if(num == 2){
            System.out.println(i);

         }
       

        }
        

    }






}
    

    

