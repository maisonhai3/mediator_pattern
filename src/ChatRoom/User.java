package ChatRoom;

public class User {
    private String name;
    private ChatRoomMediator chatRoom;

    public User(String name, ChatRoomMediator chatRoom){
        this.name = name;
        this.chatRoom = chatRoom;
    }

    public void sendMessage(String message){
        chatRoom.sendMessage(this, message);
    };

    public void receiveMessage(String message){
        IO.println(this.name + "receives a new message: " + message);
    }

    public void joinRoom(){
        chatRoom.addUser(this);
    };
    public void leaveRoom(){
        chatRoom.removeUser(this);
    };
}
