class Cooking extends Thread {
    public void run() {

        System.out.println("Your food if being prepared...[" + Thread.currentThread().getName() + "]");
        try {
            sleep(5000);

        } catch (InterruptedException e) {

            // TODO Auto-generated catch block.

            e.printStackTrace();

        }

        System.out.println("Your food is prepared...[" + Thread.currentThread().getName() + "]");

    }

}

public class ThreadExample1 {

    public static void main(String args[]) throws InterruptedException {

        Thread.currentThread().setName("Waiter");

        System.out.println("Waiter took your order...[" + Thread.currentThread().getName() + "]");

        Cooking t1 = new Cooking();
        t1.setName("Cook");
        t1.start(); // Cooking started

        t1.join(); // Waiter will wait here till food is cooked.

        System.out.println("Waiter Serving food...[" + Thread.currentThread().getName() + "]");
    }
}
