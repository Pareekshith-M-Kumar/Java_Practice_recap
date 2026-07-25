package Threads;

class BankAccount {
    private int balance = 1000;
    // Only one thread can withdraw at a time
    public synchronized void withdraw(int amount) {
        if(balance >= amount) {
            System.out.println(
                    Thread.currentThread().getName()
                    + " withdrew " + amount);
            balance -= amount;
            System.out.println("Remaining Balance : " + balance);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }
}
class WithdrawTask implements Runnable {
    private BankAccount account;
    private int amount;
    public WithdrawTask(BankAccount account,int amount){
        this.account=account;
        this.amount=amount;
    }
    @Override
    public void run() {
        account.withdraw(amount);
    }

}

public class Th04 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        Thread t1 =
                new Thread(new WithdrawTask(account,700),"Rahul");
        Thread t2 =
                new Thread(new WithdrawTask(account,500),"Aman");
        t1.start();
        t2.start();
    }
    
}
