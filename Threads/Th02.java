package Threads;
//we use runnable instead of Thread classs because a child class cannot extend 2 classes so we use runnable eg:
//class child extends parent implements Runnable


class DownloadTask implements Runnable {

    @Override
    public void run() {

        System.out.println("Downloading using Runnable");

    }

}
public class Th02 {
    public static void main(String[] args) {
        DownloadTask task = new DownloadTask();

        Thread thread = new Thread(task);

        thread.start();

        System.out.println("Main Thread");
    }
    
}
