package heairarchical;

public class Bank {


    double bankBalance;

     void calculateBalance() {
        
    }

    void deposit(double amount){
 
        if(amount>0){
            bankBalance+=amount;
            System.out.println("Diposit success :"+bankBalance);
        }
        else{
            System.out.println("Invalid Amount");
        }
    }
    




    public static void main(String[] args) {
        SBI sbi=new SBI();
        sbi.calculateBalance();
        System.out.println("Sbi bank Balance:"+sbi.bankBalance);
        sbi.deposit(50000);
        

        HDFC hdfc= new HDFC();
        hdfc.calculateBalance();
        System.out.println("Hdfc Bank Balance:"+hdfc.bankBalance); 
        hdfc.deposit(70000);
    }
    
}
