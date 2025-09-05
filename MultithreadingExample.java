// Class that extends Thread
class MyThread extends Thread {
    private String threadName;

    // Constructor to set the thread name
    public MyThread(String name) {
        this.threadName = name;
    }

    // The run method is where the thread's task is defined
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(threadName + " - Count: " + i);
            try {
                // Sleep for a short duration to simulate work
                Thread.sleep(500); // Sleep for 500 milliseconds
            } catch (InterruptedException e) {
                System.out.println(threadName + " interrupted.");
            }
        }
        System.out.println(threadName + " has finished execution.");
    }
}

// Main class
public class MultithreadingExample {
    public static void main(String[] args) {
        // Creating two threads
        MyThread thread1 = new MyThread("Thread 1");
        MyThread thread2 = new MyThread("Thread 2");

        // Starting the threads
        thread1.start();
        thread2.start();

        // Optionally, wait for threads to finish
        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("Main thread has finished execution.");
    }
}