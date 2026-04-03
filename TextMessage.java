public class TextMessage extends Message {

  TextMessage(String sender, String text) {
    super(sender, "Text", text);
  }

  @Override
  public void displayMessage() {
    System.out.println(getSender() + ": " + getContent());
  }

  @Override
  public void sendMessage() {
    System.out.println("Message sent: '" + getContent() + "'");
  }

}
