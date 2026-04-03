public class TextMessage extends Message {

  TextMessage(String sender, String text) {
    super(sender, "Text", text);
  }

  @Override
  public String displayMessage() {
    System.out.println(getSender() + ": " + getContent());
  }

  @Override
  public String sendMessage() {
    TextMessage()
    if (text.indexOf(".")) {
      System.out.println("Invalid content type for text message.");
    } else {
      System.out.println("Message sent: " + getContent());
    }
  }

}