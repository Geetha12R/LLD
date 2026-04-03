
enum MessageType {
  TEXT, IMAGE, AUDIO, VIDEO
}

public abstract class Message {
  private String messageText;

  public String getMessageText() {
    return messageText;
  }

  public abstract void sendMessage(String text);

  public void displayMessageType(MessageType type) {
    System.out.println("Message Type: " + type);
  }
}

public class TextMessage extends Message {

}