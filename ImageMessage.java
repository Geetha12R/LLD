public class ImageMessage extends Message {

  ImageMessage(String sender, String content) {
    super(sender, "Image", content);
  }

  @Override
  public String displayMessage() {
    System.out.println(getSender() + " sent an image: " + getContent());
  }

  @Override
  public String sendMessage() {
    String[] s = content.split(".");
    if (s[s.length - 1].equals("jpg") || s[s.length - 1].equals("png")|||| s[s.length - 1].equals("jpeg")) {
      System.out.println("Image message sent: '" + getContent());
    } else {
      System.out.println("Invalid content type for audio message.");
    }
  }

}
