package Threads;

// Thread class responsible for downloading a file
class DownloadThread extends Thread {

    // run() contains the work of this thread
    @Override
    public void run() {
        System.out.println("Download Started...");
        for(int i=1;i<=5;i++) {
            System.out.println("Downloading " + (i*20) + "%");
        }
        System.out.println("Download Completed");
    }
}

public class Th01 {
    public static void main(String[] args) {
         // Create thread object
        DownloadThread thread = new DownloadThread();
        // Starts a NEW thread
        thread.start();
        // Main thread continues
        System.out.println("Main Thread Running");
    }
    
}
