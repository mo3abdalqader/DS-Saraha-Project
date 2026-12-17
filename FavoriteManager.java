import java.io.*;
import java.util.*;

public class FavoriteManager {
    HashMap<Integer, Queue<Message>> favs = new HashMap<>();

    FavoriteManager() throws IOException {
        File f = new File("data/favorites.txt");
        if (!f.exists()) return;
        Scanner in = new Scanner(f);
        while (in.hasNextLine()) {
            String[] p = in.nextLine().split(",", 3);   // ownerId,senderId,text
            int owner = Integer.parseInt(p[0]);
            add(owner, new Message(Integer.parseInt(p[1]), owner, p[2]));
        }
        in.close();
    }

    void add(int owner, Message m) {
        favs.computeIfAbsent(owner, k -> new LinkedList<>()).add(m);
    }

    boolean removeOldest(int owner) {
        Queue<Message> q = favs.get(owner);
        return q != null && q.poll() != null;
    }

    void show(int owner) {
        Queue<Message> q = favs.get(owner);
        if (q == null || q.isEmpty()) { System.out.println("No favorites"); return; }
        for (Message m : q) System.out.println("From " + m.sender + ": " + m.text);
    }

    void save() throws IOException {
        PrintWriter out = new PrintWriter("data/favorites.txt");
        for (int owner : favs.keySet())
            for (Message m : favs.get(owner))
                out.println(owner + "," + m.sender + "," + m.text);
        out.close();
    }
}