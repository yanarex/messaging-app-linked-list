# Messaging App with Singly Linked List

A Java simulation of a simple messaging application where messages for three users (Alice, Bob, and Carol) are stored in a custom singly linked list, sorted chronologically by timestamp.

## Features

- Send and receive messages between three users
- Messages are automatically inserted in chronological order using a custom `SinglyLinkedList<E>`
- App open/close state controls when messages can be received
- Notification counter tracks unread messages
- Delete messages by timestamp
- Display full conversation history

## Project Structure

| File | Description |
|------|-------------|
| `HW1.java` | Main class — reads commands from a file and drives the app logic |
| `Person.java` | Represents a user with a linked list of messages and a notification count |
| `SinglyLinkedList.java` | Generic singly linked list with time-ordered insert and delete |
| `hw1in1.txt` | Sample input file 1 |
| `hw1in2.txt` | Sample input file 2 |

## Requirements

- Java 8 or higher

## Compile & Run

```bash
javac HW1.java Person.java SinglyLinkedList.java
java HW1 hw1in1.txt
```

## Input Format

Each line in the input file is a command:

| Command | Format | Description |
|---------|--------|-------------|
| `OpenApp` | `OpenApp` | Opens the app and prints notification counts |
| `CloseApp` | `CloseApp` | Closes the app so messages can be received |
| `SendMessage` | `SendMessage HHMMSS Alice Hello` | Sends a message (only when app is open) |
| `ReceiveMessage` | `ReceiveMessage HHMMSS Bob Hi there` | Receives a message (only when app is closed) |
| `DeleteMessage` | `DeleteMessage HHMMSS Alice` | Deletes the message at the given timestamp |
| `DisplayConversation` | `DisplayConversation Alice` | Prints the full conversation |

Timestamps are in `HHMMSS` (24-hour) format and are used as the sort key.

## Author

Tony Arrington — 2023
