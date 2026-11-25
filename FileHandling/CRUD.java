// package FileHandling;

// import java.io.File;
// import java.io.FileReader;
// import java.io.FileWriter;
// import java.io.IOException;
// import java.util.Scanner;

// public class CRUD {
//     // Scanner sc = new Scanner(System.in);



//     void createFile()
//     {
//         Scanner c =new Scanner(System.in);
      
//         System.out.println("Enter File name");
//           String name =c.nextLine();

//         File file = new File("C:\\Users\\Aniket\\Desktop\\FileHandling\\"+name);

//         try{
//             if(file.createNewFile()){
//                 System.out.println("File is Created");
//             }else{
//                 System.out.println("File is Already Exist");
//             }
         
         
//     }catch(IOException e){
//         e.printStackTrace();
//     }

//     }

//     void writeDataFile() 
//     {
//         Scanner w = new Scanner(System.in);

//         System.out.println("Enter File Name");
//         String name = w.nextLine();
        

//         try {
//             FileWriter fw = new FileWriter("C:\\Users\\Aniket\\Desktop\\FileHandling\\"+name,true);

//             System.out.println("Write your data");
//             String write = w.nextLine();
//             fw.write("\n"+write);
//             // fw.flush();
//             fw.close();
//             System.out.println("Data added in file");

            
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
        



//     }
    
//     void readDataFile()
//     {
//          Scanner w = new Scanner(System.in);

//         System.out.println("Enter File Name");
//         String name = w.nextLine();

//         try {
//             FileReader fr = new FileReader("C:\\Users\\Aniket\\Desktop\\FileHandling\\"+name);
//             int data;
//             while((data =fr.read()) !=-1){
//                 System.out.print((char)data);

//             }
           
            
//         } catch (IOException e) {
//             e.printStackTrace();

//         }

//     }

//     void dealetDataFile()
//     {
//         Scanner w = new Scanner(System.in);

//         System.out.println("Enter File Name");
//         String name = w.nextLine();

    
//             File file = new File("C:\\Users\\Aniket\\Desktop\\FileHandling\\"+name);
//             if(file.delete()){
//                 System.out.println("file is deleted");
//             }
//             else{
//                 System.out.println("File not found or cannot be deleted");
//             }
            
            

            
        


//     }



//     public static void main(String[] args) {

//         Scanner sc =new Scanner(System.in);

//         System.out.println("1.Create File");
//         System.out.println("2.Write Data In File");
//         System.out.println("3.Read Data In File");
//         System.out.println("4.Delete Data File");

//         System.out.println(" Enter your choice");
//         int choice = sc.nextInt();

//         CRUD data = new CRUD();

//         if(choice == 1){
//             data.createFile();
//         }
//         else if(choice == 2){
//             data.writeDataFile();
//         }
//         else if(choice == 3){
//             data.readDataFile();
//         }
//         else if (choice ==4){
//             data.dealetDataFile();
//         }
        
        
//     }

// }
