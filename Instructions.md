# Messaging App 
## Goal
The goal of this assignment is to assess your understanding and implementation of abstraction and polymorphism by designing and implementing different message types for a messaging application.

![messages-image](polymorphism.png)

## Requirements
1. Design and implement a messaging application that supports different types of messages.
2. The application should support the following message types:
  - Text Message: Users can send text-based messages.
  - Image Message: Users can send messages with attached images (content type should have .png, .jpg, etc.).
  - Video Message: Users can send messages with attached videos (content type should have .mp4, etc.).
  - Audio Message: Users can send messages with attached audio clips (content type should have .wav, .mp3, etc.)

## Tasks
1. Design an abstract Message class with appropriate methods for sending and displaying messages.
2. Implement subclasses for each message type that inherit from the Message class and provide specific behavior.
3. Write a driver program to create instances of message types, interact with them, and demonstrate abstraction and polymorphism.

## Expectations
1. Your design should demonstrate a clear understanding of abstraction and polymorphism.
2. The Message class should provide a common interface for sending and displaying messages.
3. Each message type subclass should override methods to customize behavior according to the specific message type.
4. The driver program should create instances of message types, interact with them using base class methods, and showcase abstraction and polymorphism.

## Sample Test Cases

**Test Case 1: Text Message**
- Input:
  - Message type: Text message
  - Sender: "Alice"
  - Content: "Hello, how are you?"
- Output:
  - Display message: "Alice: Hello, how are you?"
  - Send message: "Message sent: 'Hello, how are you?'"

**Test Case 2: Image Message**
- Input:
  - Message type: Image message
  - Sender: "Bob"
  - Content: "sunset.jpg"
- Output:
  - Display message: "Bob sent an image: sunset.jpg"
  - Send message: "Image message sent: 'sunset.jpg'"

**Test Case 3: Video Message**

- Input:
  - Message type: Video message
  - Sender: "Charlie"
  - Content: "vacation.mp4"
- Output:
  - Display message: "Charlie sent a video: vacation.mp4"
  - Send message: "Video message sent: 'vacation.mp4'"

**Test Case 4: Audio Message**

- Input:
  - Message type: Audio message
  - Sender: "David"
  - Content: "song.wav"
- Output:
  - Display message: "David sent an audio: song.wav"
  - Send message: "Audio message sent: 'song.wav'"

**Test Case 5: Sending an Invalid Content Type**
- Input:
  - Message type: Image message
  - Sender: "Eve"
  - Content: "notes.txt"
- Output:
  - Display error message: "Invalid content type for image message."
  - Reject sending: "Cannot send message with content type 'txt'."
