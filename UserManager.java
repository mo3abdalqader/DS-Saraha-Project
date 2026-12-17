import java.io.*;
import java.util.*;

public class UserManager {
    HashMap<Integer, User> users = new HashMap<>();
    int nextId = 1;

    UserManager() throws IOException {
        File f = new File("data/users.txt");
        if (!f.exists()) return;
        Scanner in = new Scanner(f);
        while (in.hasNextLine()) {
            String[] p = in.nextLine().split(",", 4);
            int id = Integer.parseInt(p[0]);
            User u = new User(id, p[1], p[2]);
            if (p.length > 3 && !p[3].isEmpty())
                for (String c : p[3].split(";")) u.contacts.add(Integer.parseInt(c));
            users.put(id, u);
            nextId = Math.max(nextId, id + 1);
        }
        in.close();
    }

    int register(String username, String password) {
        for (User u : users.values())
            if (u.username.equals(username)) return -1;
        int id = nextId++;
        users.put(id, new User(id, username, password));
        return id;
    }

    User login(String username, String password) {
        for (User u : users.values())
            if (u.username.equals(username) && u.password.equals(password)) return u;
        return null;
    }

    boolean removeContact(User u, int id) {
        return u.contacts.remove(Integer.valueOf(id));   // الرسايل مبتتمسحش
    }

    void save() throws IOException {
        PrintWriter out = new PrintWriter("data/users.txt");
        for (User u : users.values()) {
            StringBuilder sb = new StringBuilder();
            for (int c : u.contacts) sb.append(c).append(";");
            out.println(u.id + "," + u.username + "," + u.password + "," + sb);
        }
        out.close();
    }
}