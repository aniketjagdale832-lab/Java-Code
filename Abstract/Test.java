package Abstract;

public class Test extends Student {

    @Override 
    void login(int id){
        System.out.println("Id:"+id);

    }

    @Override 
    void register(String name,int age){
        System.out.println("Name:"+ name);
        System.out.println("Age:"+ age);

    }

    @Override 
    void work(String workName){
    

        System.out.println("Work Name:"+workName);
    }
    public static void main(String[] args) {
        Test t= new Test();
        t.login(10);
        t.register("aniket",21);
        t.work("Software testing");
    }

    
}
