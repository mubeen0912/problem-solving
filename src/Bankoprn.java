import java.util.Scanner;

class BankAmount{
    String HolderName = "Mohamed Mubeen";
    String AccountNumber = "22ec46";
    double Balance = 50000;

    void deposit(double amount){
        Balance = Balance+amount;
        System.out.println("The Balance amount after depositing"+Balance);
    }
    void withdraw(double amount1){
        if((Balance-amount1)==0){
            System.out.println("Balance amount should not be empty");
        }
        else{
            Balance=Balance-amount1;
            System.out.println("After withdrawing the money , Remaining balance is "+ Balance);
        }
    }
}
class SavingsAccount extends BankAmount{
    double InterestRate =350;
    void calculatinginteresting(){
        double Interest = Balance * InterestRate/100;
        Balance = Balance + Interest;
        System.out.println("After adding the interests remaining balance is "+Balance);
    }
}
class Bankoprn extends SavingsAccount {
    public static void main(String[] args) {
        Bankoprn obj = new Bankoprn();
        System.out.println("Holder name "+obj.HolderName);
        System.out.println("Holder Account number "+obj.AccountNumber);
        System.out.println("Initail Amount "+obj.Balance);
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the amount to deposit ");
        int amount = s.nextInt();
        obj.deposit(amount);
        System.out.println("Enter the amount to Withdraw ");
        int amount1=s.nextInt();
        obj.withdraw(amount1);
        obj.calculatinginteresting();

    }
}
