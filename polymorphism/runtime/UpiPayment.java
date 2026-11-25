package runtime;

public class UpiPayment extends Payment {

    @Override //Annotation ->it show the extra 
    void pay(){
        //  super.pay();
        System.out.println("pay using UPI");

    }

    public static void main(String[] args) {
        UpiPayment upi=new UpiPayment();
        upi.pay();
    }
    
}
