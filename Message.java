public abstract class Message {
  private String messageType;
  private String sender;
  private String content;

  Message(String sender, String messageType, String content) {
    this.messageType = messageType;
    this.sender = sender;
    this.content = content;
  }

  public void displayMessageType() {
    System.out.println("Message Type: " + messageType + " message");
  }

  public String getContent() {
    return content;
  }

  public String getSender() {
    return sender;
  }

  public abstract String displayMessage();

  public abstract String sendMessage();

}
