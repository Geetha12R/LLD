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

  QuestionType(QType qType, String qText) {
    this.questionText = qText;
    this.type = qType;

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

  ShortAnswerQuestion(String question) {
    super(QType.SHORT_ANSWER, question);
  }

  @Override
  public void acceptResponse(String answer) {
    if (answer.length() > 30) {
      System.out.println("Reject user response: " + answer);
      System.out.println("Response should be limited to 30 characters.");
    } else
      setAnswer(answer);
  }
}

class LongAnswerQuestion extends QuestionType {

  LongAnswerQuestion(String question) {
    super(QType.LONG_ANSWER, question);
  }
}

class SingleAnswerMCQ extends QuestionType {
  List<String> options = new ArrayList<>();

  SingleAnswerMCQ(String question, String[] option) {
    super(QType.SINGLE_ANSWER_MCQ, question);
    for (String each : option) {
      options.add(each);
    }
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

  MultipleAnswerMCQ(String question, String[] option) {
    super(QType.MULTIPLE_ANSWER_MCQ, question);
    for (String each : option) {
      options.add(each);
    }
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
    char label = 'a';
    for (String each : userResponses) {
      System.out.print(label + ") " + each + " ");
      label++;
    }
    System.out.println();
  }
}