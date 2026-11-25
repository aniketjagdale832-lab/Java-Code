 package Exception;

public class Throws {
    void check() throws ArithmeticException
    {
        System.out.println(10/0);

    }

    public static void main(String[] args) {
        Throws t = new Throws();
        try {
            t.check();
            
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
       
    }
    
}
