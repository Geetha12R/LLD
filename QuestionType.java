import java.util.ArrayList;
import java.util.List;

enum QType {
  SHORT_ANSWER,
  LONG_ANSWER,
  SINGLE_ANSWER_MCQ,
  MULTIPLE_ANSWER_MCQ
};

class QuestionType {

  String questionText;
  QType type;
  String answer;

  QuestionType(String qType, String qText) {
    this.questionText = qText;
    if (qType.trim().equals("SHORT ANSWER"))
      this.type = QType.SHORT_ANSWER;
    else if (qType.trim().equals("LONG ANSWER"))
      this.type = QType.LONG_ANSWER;
    else if (qType.trim().equals("SINGLE ANSWER MCQ"))
      this.type = QType.SINGLE_ANSWER_MCQ;
    else if (qType.trim().equals("MULTIPLE ANSWER MCQ"))
      this.type = QType.MULTIPLE_ANSWER_MCQ;
    else
      System.out.println("Invalid Question Type");
  }

  public void acceptResponse(String answer) {
    setAnswer(answer);
  }

  protected void getAnswer() {
    System.out.println("User response: " + answer);
  }

  protected void setAnswer(String answer) {
    this.answer = answer;
  }

  public void displayQuestion() {
    System.out.println("Question: " + questionText);
  }

  public void displayQuestionType() {
    System.out.println("Question Type: " + type);
  }

}

class ShortAnswerQuestion extends QuestionType {

  ShortAnswerQuestion() {
    super("SHORT ANSWER", "What is the capital of India?");
  }

  @Override
  public void acceptResponse(String answer) {
    if (answer.length() > 30)
      System.out.println("Response should be limited to 30 characters.");
    else
      setAnswer(answer);
  }
}

class LongAnswerQuestion extends QuestionType {

  LongAnswerQuestion() {
    super("LONG ANSWER", "Describe your weekend plans.");
  }
}

class SingleAnswerMCQ extends QuestionType {
  List<String> options = new ArrayList<>();

  SingleAnswerMCQ() {
    super("SINGLE ANSWER MCQ", "What is the capital of France?");
    options.add("London");
    options.add("Paris");
    options.add("Berlin");
    options.add("Madrid");
  }

  public void displayOptions() {
    char label = 'a';
    for (String option : options) {
      System.out.print(label + ") " + option + "  ");
      label++;
    }
    System.out.println();
  }
}

class MultipleAnswerMCQ extends QuestionType {
  List<String> options = new ArrayList<>();
  List<String> userResponses = new ArrayList<>();

  MultipleAnswerMCQ() {
    super("MULTIPLE ANSWER MCQ", "Select your favorite colors.");
    options.add("Red");
    options.add("Green");
    options.add("Blue");
    options.add("White");
  }

  public void displayOptions() {
    char label = 'a';
    for (String option : options) {
      System.out.print(label + ") " + option + "  ");
      label++;
    }
    System.out.println();
  }

  @Override
  public void acceptResponse(String answer) {
    String[] parts = answer.split(" ");
    for (String each : parts) {
      userResponses.add(each);
    }
  }

  @Override
  protected void getAnswer() {
    System.out.print("User response: ");
    for (String each : userResponses) {
      System.out.print(each + " ");
    }
    System.out.println();
  }
}
