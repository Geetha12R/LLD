# Google Form Question Types 

## Goal
The goal of this assignment is to assess your understanding and implementation of inheritance by designing and implementing different question types for a Google Form application.

![questions-image](question.png)

## Requirements
1. Design and implement a Google Form application that allows users to answer a variety of question types.
2. The application should support the following question types:
  - Short Answer Question: Users can provide a response with a maximum of 30 characters.
  - Long Answer Question: Users can provide responses without any length limit.
  - Single Answer Multiple Choice Question (MCQ): Users can select one choice from a list of provided options.
  - Multiple Answer Multiple Choice Question (MCQ): Users can select multiple choices from a list of provided options.


## Tasks
1. Design the Question base class with appropriate methods for displaying and accepting user responses.
2. Implement subclasses for each question type that inherit from the Question base class and provide specific behavior.
3. Write a driver program to create instances of question types, interact with them, and demonstrate inheritance.

## Expectations
1. Your design should demonstrate a clear understanding of inheritance.
2. The Question base class should provide a common interface for displaying and evaluating responses.
3. Each question type subclass should override methods to customize behavior according to the specific question type.
4. The driver program should create instances of question types, interact with them using base class methods, and showcase inheritance.

## Sample Test Cases 

**Test Case 1: Short Answer Question**
- Input:
  - Question type: Short answer
  - Question text: "What is your name?"
- Output:
  - Display question: "What is your name?"
  - Accept user response: "John"

**Test Case 2: Long Answer Question**
- Input:
  - Question type: Long answer
  - Question text: "Describe your weekend plans."
- Output:
  - Display question: "Describe your weekend plans."
  - Accept user response: "I plan to go hiking and spend time with family."

**Test Case 3: Single Answer MCQ**
- Input:
  - Question type: Single answer MCQ
  - Question text: "What is the capital of France?"
  - Choices: ["Paris", "London", "Berlin", "Madrid"]
- Output:
  - Display question: "What is the capital of France?"
  - Display choices: "a) Paris b) London c) Berlin d) Madrid"
  - Accept user response: "Paris"

**Test Case 4: Multiple Answer MCQ**
- Input:
  - Question type: Multiple answer MCQ
  - Question text: "Select your favorite colors."
  - Choices: ["Red", "Blue", "Green", "Yellow"]
- Output:
  - Display question: "Select your favorite colors."
  - Display choices: "a) Red b) Blue c) Green d) Yellow"
  - Accept user response: ["Red", "Blue"]

**Test Case 5: Short Answer exceeded Word Limit**
- Input:
  - Question type: Short answer
  - Question text: "What is your favorite book?"
- Output:
  - Display question: "What is your favorite book?"
  - Reject user response: "I cannot think of anyone particular book as my favourite."
  - Display Error Message: "Response should be limited to 30 characters."