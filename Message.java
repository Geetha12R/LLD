
public abstract class Message {
  private String messageText;

  Message(String message) {
    this.messageText = message;
  }

  public String getMessageText() {
    return messageText;
  }
}