public class ImageMessage extends Message {
  private boolean flag = false;

  ImageMessage(String sender, String content) {
    super(sender, "Image", content);
  }

  @Override
  public String displayMessage() {
    String[] s = getContent().split(".");
    if (s[s.length - 1].equals("jpg") || s[s.length - 1].equals("png") || s[s.length - 1].equals("jpeg")) {
      System.out.println(getSender() + " sent an image: " + getContent());
    } else {
      flag = true;
      System.out.println("Invalid content type for image message.");
    }
  }

  @Override
  public String sendMessage() {
    String[] s = getContent().split(".");
    if (s[s.length - 1].equals("jpg") || s[s.length - 1].equals("png") || s[s.length - 1].equals("jpeg")) {
      System.out.println("Image message sent: '" + getContent());
    } else {
      System.out.println("Invalid content type for audio message.");
    }
  }

}
