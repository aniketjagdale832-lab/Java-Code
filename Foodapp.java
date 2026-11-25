// import java.util.Scanner;

// public class Foodapp {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);

//         System.out.println("Welcome to Food Delivery Application");


//         System.out.println("1.Pori Bhaji-250Rs");
//         System.out.println("2.Pizza -400Rs");
//         System.out.println("3.Burger -220Rs");
//         System.out.println("4.Vadapav-30Rs");
//         System.out.println("5.samosa-20Rs");
//         System.out.println("6.Puneri Misal-130Rs");
//         System.out.println("7.chikaen Biryani-200Rs");
//         System.out.println("8.Veg Biryani-140Rs");
//         System.out.println("9.Sandwitch-120Rs");
//         System.out.println("10.Pav Bhaji -110Rs");


//         System.out.println("\n What you want order choice now");

//         String orderName ="";
//         int choice =sc.nextInt();
//         int qty=0;
//         double orderPrice=0;
//         double totalPrice=0;
//         double discount=0;
//         int gst=0;
//         int serviceCharge=0;
//         double finalPrice=0;



//         if(choice==1){
//             orderName="Puri Bhaji";
//             orderPrice=250;
//             System.out.println("How many quantity you want...");
//             qty = sc.nextInt();
//             totalPrice = orderPrice*qty;
//             if(totalPrice>1000){
//                 // discount=5;
//                discount=totalPrice*0.05;
//                 totalPrice-=discount;
//                 System.out.println("You Got Free Delivery");
//                 gst=45;
//                 serviceCharge=20;
//                 finalPrice=totalPrice+gst+serviceCharge;
//             }


//         }

//         if(choice==2){
//             orderName="Pizza";
//             System.out.println("choice your pizza");
//             orderPrice=400;
//             System.out.println("How many quantity you want...");
//             qty = sc.nextInt();
//             totalPrice = orderPrice*qty;
//             if(totalPrice>1000){
//                 // discount=5;
//                discount=totalPrice*0.05;
//                 totalPrice-=discount;
//                 System.out.println("You Got Free Delivery");
//                 gst=45;
//                 serviceCharge=20;
//                 finalPrice=totalPrice+gst+serviceCharge;
//             }


//         }
//         if(choice==3){
//             orderName="Burger";
//             orderPrice=220;
//             System.out.println("How many quantity you want...");
//             qty = sc.nextInt();
//             totalPrice = orderPrice*qty;
//             if(totalPrice>1000){
//                 // discount=5;
//                discount=totalPrice*0.05;
//                 totalPrice-=discount;
//                 System.out.println("You Got Free Delivery");
//                 gst=45;
//                 serviceCharge=20;
//                 finalPrice=totalPrice+gst+serviceCharge;
//             }


//         }
//         if(choice==4){
//             orderName="Vadapav";
//             orderPrice=30;
//             System.out.println("How many quantity you want...");
//             qty = sc.nextInt();
//             totalPrice = orderPrice*qty;
//             if(totalPrice>1000){
//                 discount=5;
//                discount=totalPrice*0.05;
//                 totalPrice-=discount;
//                 System.out.println("You Got Free Delivery");
//                 gst=45;
//                 serviceCharge=20;
//                 finalPrice=totalPrice+gst+serviceCharge;
//             }


//         }
//         if(choice==5){
//             orderName="Samosa";
//             orderPrice=20;
//             System.out.println("How many quantity you want...");
//             qty = sc.nextInt();
//             totalPrice = orderPrice*qty;
//             if(totalPrice>1000){
//                 discount=5;
//                discount=totalPrice*0.05;
//                 totalPrice-=discount;
//                 System.out.println("You Got Free Delivery");
//                 gst=45;
//                 serviceCharge=20;
//                 finalPrice=totalPrice+gst+serviceCharge;
//             }


//         }

//         System.out.println("==========Your final Reciept============ ");
//         System.out.println("Order Name          :"+orderName);
//         System.out.println("Order Price         :"+orderPrice);
//         System.out.println("qty                 :"+qty);
//         System.out.println("Discount            :"+discount);
//         System.out.println("Total Price         :"+totalPrice);
        
//         System.out.println("Gst                 :"+gst);
//         System.out.println("Service charge      :"+serviceCharge);
//         System.out.println("Final total Bill    :"+finalPrice);

//     }
    
// }
