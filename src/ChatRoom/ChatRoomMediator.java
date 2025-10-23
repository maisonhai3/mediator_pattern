package ChatRoom;

public interface ChatRoomMediator {
    public void addUser(User user);
    public void removeUser(User user);
    public void sendMessage(User sender, String message);
}
