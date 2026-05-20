package keshav.in;

public class Customer
{
    public static void main(String[] args) {
        BankAccount bankAccount=new BankAccount("001", "keshav");
        bankAccount.depositMoney(100);
        System.out.println(bankAccount.withdrawMoney(200));
        bankAccount.depositMoney(-40);
        bankAccount.withdrawMoney(0);
    }
}
