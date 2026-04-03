public class ImageMessage extends Message {

  ImageMessage(String sender, String content) {
    super(sender, "Image", content);
  }

  @Override
  public String displayMessage() {
    return getSender() + " sent an image: " + getContent();
  }

  @Override
  public String sendMessage() {
    return "Image message sent: '" + getContent() + "'";
  }

}
