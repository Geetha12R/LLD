public class ImageMessage extends Message {

  ImageMessage(String sender, String content) {
    super(sender, "Image", content);
  }

  @Override
  public void displayMessage() {
    System.out.println(getSender() + " sent an image: " + getContent());
  }

  @Override
  public void sendMessage() {
    String[] s = getContent().split("\\.");
    String ext = s[s.length - 1];
    if (ext.equals("jpg") || ext.equals("png") || ext.equals("jpeg")) {
      System.out.println("Image message sent: '" + getContent() + "'");
    } else {
      System.out.println("Cannot send message with content type '" + ext + "'.");
    }
  }

}
