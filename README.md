# AsyncQueueChat

A multi-client chat application in Java using **thread-based concurrency** and a **queue-based message system**.

This project demonstrates a **server-client architecture** where multiple clients can connect to a server concurrently. Each client runs a **dedicated reading thread** to continuously receive messages, while messages are stored in an **unread messages queue** until the user reads them.

---

## Features

- Concurrent handling of multiple clients using **threads**.
- Dedicated reading thread per client for continuous message reception.
- **Unread messages queue** for storing incoming messages reliably.
- Server-side message routing to specific clients.
- Error handling for offline or non-existent recipients.
- Simple text-based client interface for sending and reading messages.

---

## Technologies

- Java SE
- `Socket` and `ServerSocket` for networking
- `Runnable` and `Thread` for concurrency
- `JSONObject` for structured message handling
- `BufferedReader` and `BufferedWriter` for I/O streams
