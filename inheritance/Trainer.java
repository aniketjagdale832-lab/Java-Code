public class Trainer extends Person {


    int trainerId;
    String subject;

    // use constructor------------------------------------

    Trainer(int trainerId,String subject ,String name,int age,String address){
        super(name,age,address);
        this.trainerId=trainerId;
        this.subject=subject;
    }

    void showTrainer(){
        showPerson();
        System.out.println("Trainer Id :"+trainerId);
        System.out.println("subject :"+subject);

    }



    // use method----------------------------------------------
    // void setTrainer(int trainerId, String subject ,String name,int age,String address){
    //     this.trainerId=trainerId;
    //     this.subject=subject;
    //     super.setPerson(name,age,address);


    // }
    // void showTrainer(){
    //     showPerson();
    //     System.out.println("Trainer Id :"+trainerId);
    //     System.out.println("subject :"+subject);

    // }

    
}
