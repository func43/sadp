class Singleton {
    // Step 1: Create a private static instance (volatile for thread safety)
    private static volatile Singleton instance;

    // Step 2: Make the constructor private to prevent object creation
    private Singleton() {
        System.out.println("Singleton instance created!");
    }

    // Step 3: Provide a global access point with thread-safe lazy initialization
    public static Singleton getInstance() {
        if (instance == null) {  // First check (no locking)
            synchronized (Singleton.class) {
                if (instance == null) {  // Second check (with locking)
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    // Example method
    public void showMessage(String threadName) {
        System.out.println("Hello from " + threadName + " using Singleton instance " + instance.hashCode());
    }
}

public class s2q1 {
    public static void main(String[] args) {
        // Step 4: Create multiple threads trying to access Singleton instance
        Runnable task = () -> {
            Singleton singleton = Singleton.getInstance();
            singleton.showMessage(Thread.currentThread().getName());
        };

        // Create multiple threads
        Thread t1 = new Thread(task, "Thread-1");
        Thread t2 = new Thread(task, "Thread-2");
        Thread t3 = new Thread(task, "Thread-3");

        // Start threads
        t1.start();
        t2.start();
        t3.start();
    }
}

