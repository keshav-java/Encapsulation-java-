package keshav.in;

public class BankAccount {
    private String accountNumber;
    private String holderName;
    private  double balance;
    public BankAccount(String accountNumber,String holderName){
        this.accountNumber=accountNumber;
        this.holderName=holderName;
    }
    public void depositMoney( double money){
        if (money<=0){
            System.out.println("invalid deposit");
        }
        balance+=money;
    }
    public double withdrawMoney(double money){
        if (money<=0) {
            System.out.println("invalid withdraw");}
        else if (balance>= money){
            balance-=money;

        }else{
            money=balance;
            balance=0;
        }
        return money;
    }
}
