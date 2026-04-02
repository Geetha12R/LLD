import java.util.List;
import java.util.Scanner;

enum QType {
  SHORT_ANSWER,
  LONG_ANSWER,
  SINGLE_ANSWER_MCQ,
  MULTIPLE_ANSWER_MCQ
};

import java.util.ArrayList;

class QuestionType {

  String questionText;
  QType type;
  String answer;

  QuestionType(String qType, String qText) {
    this.questionText = qText;
    if (qType.trim().equals("SHORT ANSWER"))
      this.type = QType.SHORT_ANSWER;
    else if (qType.trim().equals("LONG ANSWER"))
      this.type = QType.SHORT_ANSWER;
    else if (qType.trim().equals("SINGLE ANSWER MCQ"))
      this.type = QType.SHORT_ANSWER;
    else if (qType.trim().equals("MULTIPLE ANSWER MCQ"))
      this.type = QType.SHORT_ANSWER;
    else
      System.out.println("Invalid Question Type");
  }

  public void acceptResponse(String answer) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your answer: ");
    setAnswer(sc.nextLine());
    sc.close();
  }

  protected void getAnswer() {
    System.out.println("Accept user response: " + answer);
  }

  protected void setAnswer(String answer) {
    this.answer = answer;
  }

  public void displayQuestion() {
    System.out.println(" Question: " + questionText);
  }

  public void displayQuestionType() {
    System.out.println(" Question Type: " + type);
  }

}

class ShortAnswerQuestion extends QuestionType {

  ShortAnswerQuestion() {
    super("SHORT ANSWER", "What is the capital of India?");
  }

  @Override
  public void acceptResponse(String answer) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your answer: ");
    String s = sc.nextLine();
    if (s.length() > 30)
      System.out.println("Response should be limited to 30 characters.");
    else
      setAnswer(sc.nextLine());
    sc.close();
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
    super("Single Answer MCQ", "What is the capital of France?");
    options.add("London");
    options.add("Paris");
    options.add("Berlin");
    options.add("Madrid");
  }

  public void displayOptions() {
    char label = 'a';
    for (String option : options) {
      System.out.print(label + ")" + option + " ");
      label++;
    }
  }
}

class MultipleAnswerMCQ extends QuestionType {
  List<String> options = new ArrayList<>();
  List<String> userResponses = new ArrayList<>();

  MultipleAnswerMCQ() {
    super("Multiple Answer MCQ", "Select your favorite colors.");
    options.add("Red");
    options.add("Green");
    options.add("Blue");
    options.add("White");
  }

  public void displayOptions() {
    char label = 'a';
    for (String option : options) {
      System.out.print(label + ")" + option + " ");
      label++;
    }
  }

  @Override
  public void acceptResponse(String answer) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your answer: ");
    String s[] = sc.nextLine().split(" ");
    for (String each : s) {
      userResponses.add(each);
    }
  }

  @Override
  protected void getAnswer() {
    System.out.print("Accept user response: ");
    for (String each : s) {
      System.out.print(each + " ");
    }
  }
}
