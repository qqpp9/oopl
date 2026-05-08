class ChatUser extends Thread {
    private String username;
    private String message;
    private int messageCount;

    public ChatUser(String name, String msg, int count) {
        this.username = name;
        this.message = msg;
        this.messageCount = count;
    }

    @Override
    public void run() {
        System.out.println("[System] " + username + " has joined the chat.");
        
        try {
            for (int i = 1; i <= messageCount; i++) {
                System.out.println(username + ": " + message + " (Msg #" + i + ")");
                // Simulate typing delay
                Thread.sleep(700); 
            }
        } catch (InterruptedException e) {
            System.err.println(username + " was interrupted.");
        }
        
        System.out.println("[System] " + username + " has left the chat.");
    }
}

public class multiThreadedChatSystem {
    public static void main(String[] args) {
        System.out.println("=== Multi-threaded Chat System Initializing ===\n");

        ChatUser user1 = new ChatUser("Alice", "Hello everyone!", 3);
        ChatUser user2 = new ChatUser("Bob", "Hey Alice, how are you?", 3);
        ChatUser admin = new ChatUser("ADMIN", "Please follow chat guidelines.", 2);

        
        admin.setPriority(Thread.MAX_PRIORITY); // 10
        user1.setPriority(Thread.MIN_PRIORITY); // 1
        user2.setPriority(Thread.MIN_PRIORITY); // 1

        System.out.println("Checking status before starting...");
        System.out.println("Is Alice active? " + user1.isAlive());

        user1.start();
        user2.start();
        admin.start();

        System.out.println("Is Alice active after start()? " + user1.isAlive());

        try {
          
            System.out.println("\n[Main Thread] Waiting for Bob to finish logging off...");
            user2.join(); 
            
            System.out.println("\n[Main Thread] Waiting for Alice to finish logging off...");
            user1.join();

            System.out.println("\n[Main Thread] Waiting for Admin to finish...");
            admin.join();

        } catch (InterruptedException e) {
            System.err.println("Main thread interrupted.");
        }

        System.out.println("\n=== All threads completed. Chat System Offline. ===");
    }
}