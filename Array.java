

public class Array {
    public static void main(String[] args) {
        // int num [] = new int[5];
        // num[0]=10;
        // num[1]=20;
        // num[2]=30;
        // num[3]=40;
        // num[4]=50;
        // System.out.println(num[0]);
        // System.out.println(num[1]);
        // System.out.println(num[2]);
        // System.out.println(num[3]);
        // System.out.println(num[4]);


        // for loop--------------------

        // negative values skip in array

        // int num [] = new int [5];
        // num[0]=10;
        // num[1]=-20;
        // num[2]=30;
        // num[3]=-40;
        // num[4]=50;
        // for( int i=0;i<5;i++){
        //     if(num[i]<0)
        //         continue;
        //     System.out.println(num[i]);

            
        // }
    

        // odd number skip

        // int num [] = new int [5];
        // num[0]=10;
        // num[1]=20;
        // num[2]=33;
        // num[3]=41;
        // num[4]=50;
        // for( int i=0;i<5;i++){
        //     if(num[i]%2==0){
        //         continue;
        //     }
        //     System.out.println(num[i]);

            
        // }


        // String emails[] = new String [5];

        // emails[0] = "aniket@gmail.com";
        // emails[1] = "rahul.com";
        // emails[2] ="shamgmail.com";
        // emails[3]= "vishal@gmail.com";
        // emails[4] = "rohit@";

        // for (int i=0;i<5;i++){
        //     if(!emails[i].contains("@") || !emails[i].endsWith(".com")){
        //         continue;
        //     }
        //     System.out.println(emails[i]);
        // }



        // int num[]=new int[5];
        // Scanner sc = new Scanner(System.in);

        // System.out.println("enter array element");
    
        // for ( int i=0;i<5;i++){
        //     System.out.println("enter element for index:" +i);
 
        //     num [i]=sc.nextInt();

        // }
        // for(int i=0;i<5;i++){
        //     System.out.println("element at index "+i+" = "+num[i]);

        // }

        // int arr1[]={10,20,30,40};

        // int sum=0;
        // for (int i=0;i<arr1.length;i++){
        //     sum=sum+arr1[i];

        // }
        // System.out.println(sum);



        // int arr1 []={10,20,30,40,50};
        // int arr2[]={50,60,70,80,90};

        // int arr3[]=new int[5];
        // for(int i=0;i<arr1.length;i++){
        //     arr3[i]=arr1[i]+arr2[i];
        // }
        // for(int i=0;i<arr3.length;i++){
        // System.out.println(arr3[i]);
        // }
       

        // find the maximum even number from the array==================
        // int arr[]={1348,1339,3421,5436,4567,9875,5678,9876,9994,9877};
        // int max=arr[0];

        // for (int i=0;i<arr.length;i++){
        //     if(arr[i]>max){
        //         if(arr[i]%2 == 0){
        //         max=arr[i];
        //     }
        // }
           
        // }
        // System.out.println(max);



        // find the maximum number from the array

            // int arr[]={ 10,20,30,34,23,45,88,54,56,67,87};
            // int max=arr[0];

            // for (int i=0;i<arr.length;i++){
            //     if(arr[i]>max){
            //         max=arr[i];                  
            //     }
            // }
            // System.out.println("maximum element: "+max);



            // find the minimum number from array=========

            // int arr2[]={30,33,43,54,65,56,45,32,12};
            // int min =arr2[0];

            // for(int i=0;i<arr2.length;i++){
            //     if(arr2[i]<min){
            //         min=arr2[i];
            //     }
            // }
            // System.out.println("minimum element: "+min);

            // find the sum of all element in an array==================

            // int arr[]={10,20,30,40,50,60};
            // int sum=0;

            // for(int i=0;i<arr.length;i++){
            //     sum=sum+arr[i];
            // }
            // System.out.println("sum of all element: "+sum);




            // find the even or odd numbre from array

            // int arr[]={10,11,13,20,24,25,40,42,41,50,56,57};
        
            // for(int i=0;i<arr.length;i++){
            //     if(arr[i] % 2 == 0){
            //         System.out.println("even number :"+arr[i]);
                    
            //     }else{
            //     System.out.println("odd number :"+arr[i]);
                
            //     }
            // }

            // even no count======================  
            //   int arr[]={10,11,13,20,24,25,40,42,41,50,56,57};
            //   int evencount =0;

            //   for(int i=0; i<arr.length;i++){
            //     if(arr[i]%2==0){
            //         evencount++;
                    
            //     }
            //   }
            //   System.out.println("total even no:"+evencount);

            // even number sum=======================================
            //  int arr[]={10,11,13,20,24,25,40,42,41,50,56,57};
            //  int evensum=0;
            //  for(int i=0;i<arr.length;i++){
            //     if(arr[i] % 2 == 0){
            //         evensum+=arr[i];
            //     }
            //  }
            //  System.out.println("Total Even no sum:"+evensum);



            // int arr[]={10,25,30,45,50,65,70};
            // int max=arr[0];

            // for( int i=0;i<arr.length;i++){
            //     if(arr[i]>max){
            //         max=arr[i];
                    
            //     }
            // }
            // System.out.println(max);

            // int arr[]={10,25,30,45,50,65,70};

            // int min=arr[0];
            // for(int i=0;i<arr.length;i++){
            //     if(arr[i]<min){
            //         min=arr[i];
            //     }
            // }
            // System.out.println("minimum number:"+min);

            // Find and print the sum of all elements.==============

            // int arr []={10,20,30,40,50};
            // int sum=0;

            // for(int i=0;i<arr.length;i++){
            //     sum=sum+arr[i];
            // }
            // System.out.println("sum:"+sum);

            // Count how many even numbers are present in the array.

        //    int arr[]={10,15,20,25,30,35,40};
           
        //    int count=0;
        //    for(int i=0;i<arr.length;i++){
        //     if(arr[i]%2==0){
        //         count++;
        //     }
        //    }
        //    System.out.println("Even count:"+count);
              

        // Count how many odd numbers are present in the array.
        // int arr[]={10,15,20,25,30,35,40};
        // int oddcount=0;

        // for(int i=0;i<arr.length;i++){
     
        //     if(arr[i]%2 !=0){
        //         oddcount++;
        //     }
        // }
        // System.out.println("odd count:"+oddcount);

        // Count how many times 10 occurs in the array.
        // int arr[] = {10, 20, 10, 30, 40, 10, 50};
        // int store=0;
        // for(int i=0;i<arr.length;i++){
        //     if(arr[i]==10){
        //         store++;

        //     }
        // }
        // System.out.println("10 occurs:"+store);

        // String arr[]= {"Aniket Balasaheb Jagdale"};

        // int store=0;
        // for( int i=0;i<arr[0].length();i++){
        //    if (arr[0].charAt(i) == 'A' || arr[0].charAt(i) == 'a') {
        //         store++;
        //     }
        // }
        // System.out.println("present in A:"+store);

// Print the array elements in reverse order.====

    //     int arr[] = {10, 20, 30, 40, 50, 60};

    //    int start=0;
    //    int end =arr.length-1;
    //    while(start<end){
    //     int digit =arr[start];
    //     arr[start]=arr[end];
    //     arr[end]=digit;
    //     start++;
    //     end--;

    //    }
    //    for(int i=0;i<arr.length;i++){

    //    System.out.print(arr[i]+" ");
    // }


        

    }
    


    
}
