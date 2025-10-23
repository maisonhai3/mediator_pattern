import ChatRoom.ChatRoom;
import ChatRoom.ChatRoomMediator;
import ChatRoom.User;

void main() {
    IO.println("=== ChatRoom Mediator Demo ===\n");

    // Create a chat room
    ChatRoomMediator chatRoom = new ChatRoom();

    // Create users
    User alice = new User("Alice", chatRoom);
    User bob = new User("Bob", chatRoom);
    User charlie = new User("Charlie", chatRoom);

    // Users join the chat room
    IO.println("--- Users joining the chat room ---");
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

    IO.println("\n=== Demo Complete ===");
}
