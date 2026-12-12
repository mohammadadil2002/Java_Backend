class BankAccount {

    private int balance = 1000;

    public void withdraw(int amount) {
    	
    	System.out.println(Thread.currentThread().getName() + " Some other logix=c ....50 lines...");
    	
    	synchronized(this) { // Only one Thread will be able to execute this block.

        if (balance >= amount) {

            System.out.println(Thread.currentThread().getName()
                    + " is processing payment...");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            balance = balance - amount;

            System.out.println(Thread.currentThread().getName()
                    + " Remaining Balance : " + balance);
 
        } else {
            System.out.println(Thread.currentThread().getName()
                    + " : Insufficient Balance");
        }
    }
 }    	

    public synchronized int getBalance() {
        return balance;
    }
}

class Customer extends Thread {

    private final BankAccount account;

    public Customer(BankAccount account, String name) {
        super(name);
        this.account = account;
    }

    @Override
    public void run() {
        account.withdraw(800);
    }
}




public class ThreadsExp {

    public static void main(String[] args)
            throws InterruptedException {

        BankAccount account = new BankAccount();

        System.out.println("Raunak's Initial Balance : "
                + account.getBalance());

        Customer t1 = new Customer(account, "Raunak (PhonePe)");
        Customer t2 = new Customer(account, "Raunak's Brother (GPay)");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance : "
                + account.getBalance());
    }
}


