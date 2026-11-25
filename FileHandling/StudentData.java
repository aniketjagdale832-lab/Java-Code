// package FileHandling;

// import java.io.FileWriter;
// import java.io.IOException;

// public class StudentData {

//       public static void main(String[] args) {

//       //   Student s1 = new Student();
//       //   s1.setId(4);
//       //   s1.setName("Rushi");
//       //   s1.setAddress("Mumbai");


//       //   try{
//       //         FileWriter fw = new FileWriter("C:\\Users\\Aniket\\Desktop\\FileHandling\\student2.txt",true);
//       //         fw.write("\n===============================\n");
//       //         fw.write("\n ID      :"+s1.getId());
//       //         fw.write("\n Name    :"+s1.getName());
//       //         fw.write("\n Address :"+s1.grtAddress());
//       //         fw.flush(); //save the data in file

//       //         System.out.println("Added data in file");

            
//       //   }catch(IOException e)
//       //   {
//       //       System.out.println(e.getMessage());

//       //   }

//       // recommended Way ============================
//       //   Student s1 = new Student();
//       //   s1.setId(4);
//       //   s1.setName("Rushi");
//       //   s1.setAddress("Mumbai");


//       //   FileWriter fw=null;
//       //   try{
//       //         fw = new FileWriter("C:\\Users\\Aniket\\Desktop\\FileHandling\\student2.txt",true);
//       //         fw.write("\n===============================\n");
//       //         fw.write("\n ID      :"+s1.getId());
//       //         fw.write("\n Name    :"+s1.getName());
//       //         fw.write("\n Address :"+s1.grtAddress());
//       //         fw.flush(); //save the data in file

//       //         System.out.println("Added data in file");

            
//       //   }catch(IOException e)
//       //   {
//       //       System.out.println(e.getMessage());

//       //   }
//       //   finally{ //finally is block  which is used to colse the resources ex: FileWriter , database connection
//       //       try {
//       //             fw.close(); // for the security
                
//       //       } catch (IOException e) {
//       //             e.printStackTrace();
//       //       }
           
//       //   }



//       FileWriter fw=null;
//       try {
//             fw = new FileWriter("C:\\Users\\Aniket\\Desktop\\FileHandling\\student2.txt",true);
//             for(int i=1;i<=100;i++){

//                     fw.write("\nvalue :"+i);
//             }
//           fw.flush();

//       } catch (IOException e) {
//             e.printStackTrace();
//       }
//       finally{
//             try {
//                    fw.close();
                
//             } catch (IOException e) {
//                   e.printStackTrace();
//             }
           
//       }
        
      
        
//       }
        
    
// }
