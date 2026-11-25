package Encapsulation;

public class Main {

    public static void main(String[] args) {
        
        User user = new User();
        user.setUsername("Aniket");
        System.out.println("UserName:"+user.getUsername());
        user.setPassword("1212");
        System.out.println("Password:"+user.getPassword());
    }
    
}
