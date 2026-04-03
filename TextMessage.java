public class TextMessage extends Message {

  TextMessage(String sender, String content) {
    super(sender, "Text", content);
  }

  @Override
  public String displayMessage() {
    return getSender() + ": " + getContent();
  }

  @Override
  public String sendMessage() {
    return "Message sent: '" + getContent() + "'";
  }

}
