import ChatRoom.ChatRoom;
import ChatRoom.ChatRoomMediator;
import ChatRoom.User;

void main() {
    MemoryMonitor.printMemoryUsage("Application Start");

    IO.println("\n=== ChatRoom Mediator Demo ===\n");

    // Create a chat room
    ChatRoomMediator chatRoom = new ChatRoom();

    // Create users
    User alice = new User("Alice", chatRoom);
    User bob = new User("Bob", chatRoom);
    User charlie = new User("Charlie", chatRoom);

    MemoryMonitor.printMemoryUsage("After Object Creation");

    // Users join the chat room
    IO.println("\n--- Users joining the chat room ---");
    alice.joinRoom();
    bob.joinRoom();
    charlie.joinRoom();

    IO.println("\n--- Alice sends a message ---");
    alice.sendMessage("Hello everyone! Alice here.");

    IO.println("\n--- Bob sends a message ---");
    bob.sendMessage("Hi Alice! This is Bob.");

    IO.println("\n--- Charlie leaves the room ---");
    charlie.leaveRoom();

    IO.println("\n--- Alice sends another message (Charlie won't receive it) ---");
    alice.sendMessage("Did Charlie leave?");

    MemoryMonitor.printMemoryUsage("Before GC");
    MemoryMonitor.forceGarbageCollection();
    MemoryMonitor.printMemoryUsage("After GC");

    IO.println("\n=== Demo Complete ===");
}
