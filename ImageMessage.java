
public class ImageMessage extends Message {
  private String flag = "";

  ImageMessage(String sender, String content) {
    super(sender, "Image", content);
  }

  @Override
  public void displayMessage() {
    String[] s = getContent().split("\\.");
    if (s[s.length - 1].equals("jpg") || s[s.length - 1].equals("png") || s[s.length - 1].equals("jpeg")) {
      System.out.println(getSender() + " sent an image: " + getContent());
    } else {
      flag = s[s.length - 1];
      System.out.println("Invalid content type for image message.");
    }
  }

  @Override
  public void sendMessage() {
    if (flag == "") {
      System.out.println("Image message sent: " + getContent());
    } else {
      System.out.println("Cannot send message with content type ." + flag);
    }
  }

}
