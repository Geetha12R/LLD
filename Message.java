
public abstract class Message {
  private String messageText;

  public String getMessageText() {
    return messageText;
  }

  public void sendMessage(String text) {
    this.messageText = text;
  }
}