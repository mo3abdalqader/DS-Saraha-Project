import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        UserManager um = new UserManager();
        MessageManager mm = new MessageManager();
        FavoriteManager fm = new FavoriteManager();

        while (true) {
            System.out.println("\n1. Register  2. Login  0. Exit");
            int c = Integer.parseInt(sc.nextLine());
            if (c == 0) break;
            System.out.print("Username: ");
            String name = sc.nextLine();
            System.out.print("Password: ");
            String pass = sc.nextLine();
            if (c == 1) {
                int id = um.register(name, pass);
                System.out.println(id == -1 ? "Username taken" : "Your ID: " + id);
            } else {
                User u = um.login(name, pass);
                if (u == null) System.out.println("Wrong data");
                else dashboard(u, sc, um, mm, fm);
            }
        }
        um.save();
        mm.save();
        fm.save();
    }

    static void dashboard(User u, Scanner sc, UserManager um, MessageManager mm, FavoriteManager fm) {
        while (true) {
            System.out.println("\n== ID " + u.id + " ==");
            System.out.println("1. Send  2. Undo  3. Sent  4. Received from ID");
            System.out.println("5. Contacts  6. Search contact  7. Remove contact");
            System.out.println("8. Add favorite  9. Remove oldest favorite  10. Show favorites  0. Logout");
            int c = Integer.parseInt(sc.nextLine());
            if (c == 0) return;

            if (c == 1) {
                System.out.print("To ID: ");
                int to = Integer.parseInt(sc.nextLine());
                System.out.print("Message: ");
                String t = sc.nextLine();
                System.out.println(mm.send(u, to, t, um) ? "Sent" : "Invalid ID");
            } else if (c == 2) {
                System.out.println(mm.undo(u) ? "Undone" : "Nothing to undo");
            } else if (c == 3) {
                mm.showSent(u);
            } else if (c == 4) {
                System.out.print("From ID: ");
                mm.showReceived(u, Integer.parseInt(sc.nextLine()));
            } else if (c == 5) {
                mm.showContacts(u);
            } else if (c == 6) {
                System.out.print("Contact ID: ");
                int id = Integer.parseInt(sc.nextLine());
                System.out.println(u.contacts.contains(id) ? "Found: ID " + id : "NOT FOUND");
            } else if (c == 7) {
                System.out.print("Contact ID: ");
                int id = Integer.parseInt(sc.nextLine());
                System.out.println(um.removeContact(u, id) ? "Removed" : "NOT FOUND");
            } else if (c == 8) {
                ArrayList<Message> r = mm.received(u);
                if (r.isEmpty()) { System.out.println("No received messages"); continue; }
                for (int i = 0; i < r.size(); i++)
                    System.out.println((i + 1) + ". From " + r.get(i).sender + ": " + r.get(i).text);
                System.out.print("Number: ");
                int n = Integer.parseInt(sc.nextLine());
                if (n < 1 || n > r.size()) System.out.println("Invalid");
                else { fm.add(u.id, r.get(n - 1)); System.out.println("Added"); }
            } else if (c == 9) {
                System.out.println(fm.removeOldest(u.id) ? "Removed" : "No favorites");
            } else if (c == 10) {
                fm.show(u.id);
            }
        }
    }
}