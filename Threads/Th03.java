package Threads;
class PrinterThread extends Thread {

    @Override
    public void run() {
        try {
            for(int i=1;i<=5;i++) {
                System.out.println("Printing Page " + i);
                // Pause only THIS thread
                Thread.sleep(1000);
            }
        }
        catch(InterruptedException e) {
            e.printStackTrace();
        }
    }
}
public class Th03 {
    public static void main(String[] args) throws InterruptedException {
        PrinterThread printer = new PrinterThread();
        printer.start();
        //printer.join();
        System.out.println("Printer Started");
    }
}
