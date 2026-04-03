
enum MessageType {
  TEXT, IMAGE, AUDIO, VIDEO
}

public abstract class Message {
  private MessageType messageType;
  private String sender;

  Message(String sender, MessageType messageType) {
    this.messageType = messageType;
    this.sender = sender;
  }

  public String getSender() {
    return sender;
  }

  public abstract void displayMessage();

  public void displayMessageType() {
    System.out.println("Message Type: " + messageType);
  }
}

public class TextMessage extends Message {
  TextMessage(String text) {
    super(text);
  }

}