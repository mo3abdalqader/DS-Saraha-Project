import java.io.*;
import java.util.*;

public class MessageManager {
    ArrayList<Message> messages = new ArrayList<>();

    MessageManager() throws IOException {
        File f = new File("data/messages.txt");
        if (!f.exists()) return;
        Scanner in = new Scanner(f);
        while (in.hasNextLine()) {
            String[] p = in.nextLine().split(",", 3);   // 3 عشان لو الرسالة فيها فاصلة
            messages.add(new Message(Integer.parseInt(p[0]), Integer.parseInt(p[1]), p[2]));
        }
        in.close();
    }

    boolean send(User from, int toId, String text, UserManager um) {
        User to = um.users.get(toId);
        if (to == null || toId == from.id) return false;   // ID غلط أو بتبعت لنفسك
        Message m = new Message(from.id, toId, text);
        messages.add(m);
        from.sent.push(m);                                 // للـ Undo
        if (!to.contacts.contains(from.id)) to.contacts.add(from.id);  // المستقبل بيضيف المرسل
        return true;
    }

    boolean undo(User u) {
        if (u.sent.isEmpty()) return false;
        messages.remove(u.sent.pop());   // بتتمسح من الليستة يعني من عند الاتنين
        return true;
    }

    void showSent(User u) {              // من الأحدث للأقدم
        boolean any = false;
        for (int i = messages.size() - 1; i >= 0; i--) {
            Message m = messages.get(i);
            if (m.sender == u.id) {
                System.out.println("To " + m.receiver + ": " + m.text);
                any = true;
            }
        }
        if (!any) System.out.println("No sent messages");
    }

    void showReceived(User u, int fromId) {
        boolean any = false;
        for (Message m : messages)
            if (m.receiver == u.id && m.sender == fromId) {
                System.out.println("From " + m.sender + ": " + m.text);
                any = true;
            }
        if (!any) System.out.println("No messages from this ID");
    }    int count(int a, int b) {            // عدد الرسايل المتبادلة بين اتنين
        int n = 0;
        for (Message m : messages)
            if ((m.sender == a && m.receiver == b) || (m.sender == b && m.receiver == a)) n++;
        return n;
    }

    void showContacts(User u) {          // مرتبين بعدد الرسايل (الأكتر الأول)
        if (u.contacts.isEmpty()) { System.out.println("No contacts"); return; }
        ArrayList<Integer> list = new ArrayList<>(u.contacts);
        list.sort((a, b) -> count(u.id, b) - count(u.id, a));
        for (int id : list)
            System.out.println("ID " + id + " - " + count(u.id, id) + " messages");
    }

    ArrayList<Message> received(User u) {   // هنحتاجها في الـ Favorites
        ArrayList<Message> r = new ArrayList<>();
        for (Message m : messages)
            if (m.receiver == u.id) r.add(m);
        return r;
    }

    void save() throws IOException {
        PrintWriter out = new PrintWriter("data/messages.txt");
        for (Message m : messages)
            out.println(m.sender + "," + m.receiver + "," + m.text);
        out.close();
    }
}