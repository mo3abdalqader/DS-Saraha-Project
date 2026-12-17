import java.util.ArrayList;
import java.util.Stack;

public class User {
    int id;
    String username, password;
    ArrayList<Integer> contacts = new ArrayList<>();
    Stack<Message> sent = new Stack<>();

    User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }
}