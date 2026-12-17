public class Message {
    int sender, receiver;
    String text;

    Message(int sender, int receiver, String text) {
        this.sender = sender;
        this.receiver = receiver;
        this.text = text;
    }
}