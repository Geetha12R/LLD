public class TextMessage extends Message {
  private String flag = "";

  TextMessage(String sender, String text) {
    super(sender, "Text", text);
  }

  @Override
  public void displayMessage() {
    if (getContent().indexOf(".") != -1) {
      String[] s = getContent().split("\\.");
      System.out.println(s.toString());
      flag = s[s.length - 1];
      System.out.println("Invalid content type for text message.");
    } else {
      System.out.println(getSender() + ": " + getContent());
    }
  }

  @Override
  public void sendMessage() {
    // TextMessage()
    if (flag != "") {
      System.out.println("Cannot send message with content type ." + flag);
    } else {
      System.out.println("Message sent: " + getContent());
    }
  }

}