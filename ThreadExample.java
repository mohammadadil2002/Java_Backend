class PrintNumbers extends Thread{

    public void run(){
       
        // RUNNING
        System.out.println("PrintNumbers.run()....");
        
        for(int i = 0; i < 10; i++ ){

            System.out.println("Number is :" + i);

            if(i==5){
                System.out.println("Sending " +Thread.currentThread().getName() + "to sleeping waiting staaate");

                try{
                    Thread.currentThread().sleep(5000); // Sleeep for 5 sec

                }catch (InterruptedException e){
                    
                    // TODO Auto-generated catch block\
                    e.printStackTrace();

                }

                System.out.println("Sleep time over... Starting execcuing again");
            }
        }
    } // Terminated

}
public class ThreadExample {
    
    public static void main(String args[]){

        PrintNumbers numbers = new PrintNumbers(); // NEW

        numbers.start(); // RUNNABLE
    }
}
