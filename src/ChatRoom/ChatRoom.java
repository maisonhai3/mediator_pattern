package ChatRoom;

import java.util.ArrayList;
import java.util.List;

public class ChatRoom implements ChatRoomMediator{
    private List<User> users;

    public ChatRoom(){
        this.users = new ArrayList<User>();
    }

    @Override
    public void addUser(User user){
        this.users.add(user);
    };

    @Override
    public void removeUser(User user){
        if (this.users.contains(user)){
            this.users.remove(user);
        }
    };

    @Override
    public void sendMessage(User sender, String message){
        for (User user : users){
            if (user != sender){
                user.receiveMessage(message);
            }
        }
    };
}
