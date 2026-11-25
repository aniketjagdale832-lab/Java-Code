public class JavaTrainer  extends Trainer{

    String project;

    // use constructor--------------------------
     JavaTrainer(int TrainerId,String subject,String name,int age,String address,String project) {
        super(TrainerId,subject,name,age,address);
        this.project=project;
        showJavaTariner();


    }

    void showJavaTariner(){
         showTrainer();
         System.out.println("Project :"+project);
        

    }
    







    // use method---------------------------------------------
    // void setJavaTrainer(String project,int trainerId,String subject,String name,int age,String address){

    //     this.project=project;
    //     super.setTrainer(trainerId, subject,name,age,address);
    //     // super.trainerId=trainerId;
    //     // super.subject=subject;
    //     // super.name=name;
    //     // super.age=age;
    //     // super.address=address;
        
    // }





    // void showJavaTariner(){
    //      showTrainer();
    //      System.out.println("Project :"+project);
        

    // }

    public static void main(String[] args) {
        

        // use constructor
        
        new JavaTrainer(1,"java","Aniket",20,"pune","java project");

        // second way-----------------------------------------------
        // JavaTrainer j= new JavaTrainer();
        // j.setJavaTrainer("java project",3,"java","Aniket",20,"pune");

        // j.showJavaTariner();


        // first way-------------------------------------------------------
        // j.setPerson("Aniket",20,"pune");
        // j.setTrainer(3,"java");
        // j.setJavaTrainer("java project",3,"java","Aniket",20,"pune");

        // j.showPerson();
        // j.showTrainer();
        // j.showJavaTariner();


        // j.name="aniket";
        // j.age=20;
        // j.address="pune";
        // j.trainerId= 1;
        // j.subject="java";
        // j.project="java project";


        // System.out.println("Name:"+j.name);
        // System.out.println("Age:"+j.age);
        // System.out.println("Address:"+j.address);
        // System.out.println("Trainer Id :"+j.trainerId);
        // System.out.println("subject :"+j.subject);
        // System.out.println("Project :"+j.project);

        
    }
    
}


