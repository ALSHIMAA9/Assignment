public class BankAccount {
    private String AccountId;
    private  double Balance;

    public BankAccount(double balance) {
        Balance = balance;
    }
    public BankAccount() {
        Balance = 0;
    }


    public double getBalance() {
        return Balance;
    }

    public void setBalance(double balance) {
        Balance = balance;
    }
    public String getAccountId() {
        return AccountId;
    }

    public  void withDrow(double amountPound)
    {
        if(amountPound>0) {
            if (amountPound < Balance) {
                Balance-=amountPound;
                System.out.println("withDrow is successfully process");
                return;
            }
            System.out.println("withDrow is not allowed");
            return;
        }
        System.out.println("availed input");
    }
    public void  deposit(double amountPound)
    {
        if(amountPound>0) {
           Balance+=amountPound;
            System.out.println("you add successfully");
            return;
        }
        System.out.println("availed input");
    }

    public static void main(String[] args) {
        BankAccount bankAccount=new BankAccount(1500);
        bankAccount.withDrow(100);
        System.out.println(bankAccount.getBalance());
        bankAccount.deposit(200);
        System.out.println(bankAccount.getBalance()
        );
    }
}
