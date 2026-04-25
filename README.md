# Multithreaded-Chat-App
A multi-client chat application built with Java featuring real-time messaging and dark-themed GUI. Lightweight, multi-threaded system where clients can connect to a server and exchange messages instantly.

A robust, real-time messaging prototype developed in **Java** that utilizes **Socket Programming** and **Multithreading** to enable concurrent communication between multiple clients and a central server.

## 🛠 Technical Stack
- **Language:** Java 
- **Networking:** Java Sockets (TCP/IP)
- **Concurrency:** Java Multithreading (Thread class / Runnable interface)
- **GUI (Optional):** JavaFX / Swing (Remove if CLI-only)

## 🚀 Key Features
- **Concurrent Connections:** Handles multiple client requests simultaneously using dedicated threads.
- **Bi-directional Communication:** Real-time message exchange between client and server.
- **Scalable Architecture:** Designed to support multiple users without blocking the server's main execution flow.

## 🏗 System Architecture
The application follows a **Client-Server Model**:
1.  **Server:** Listens on a specific port, accepts client connections, and spawns a new thread for each client to handle independent data streams.
2.  **Client:** Connects to the server IP and port to send and receive messages.

## Project Structure

```
multithreaded-chat-app/
├── src/
│   ├── ChatUI.java
│   ├── client.java
│   └── server.java
├── bin/
│   ├── ChatUI.class
│   ├── client.class
│   ├── server.class
│   └── server$clientHandler.class
├── .vscode/
│   ├── launch.json
│   └── settings.json
└── README.md
```

## 💻 Setup & Installation
1. Ensure you have **Java JDK** (11 or higher) installed.
2. Clone this repository:
   ```bash
   git clone [https://github.com/MRajde07/Multithreaded-Chat-App.git](https://github.com/MRajde07/Multithreaded-Chat-App.git)


## Compilation

```bash
javac -d bin src/*.java
```

## Execution

**Start Server:**
```bash
java -cp bin server
```

**Start Clients (in separate terminals):**
```bash
java -cp bin client
```

## Architecture

| Component | Description |
|-----------|-------------|
| **server.java** | Accepts connections on port 1234, manages clients, broadcasts messages |
| **client.java** | Connects to server, handles sending/receiving messages |
| **ChatUI.java** | Swing GUI for message display and input |

## Features

- Multithreaded client handling
- Real-time message broadcasting
- Dark-themed Swing GUI
- Auto-increment client naming (Client 1, Client 2, etc.)

## How It Works

1. Server listens on port 1234
2. Each client connection spawns a `clientHandler` thread
3. Messages received are broadcast to all connected clients
4. Client receives messages in a separate thread and displays in UI

## Configuration

- **Server Port**: 1234 (modify in `server.java` and `client.java`)
- **Connection**: For remote machines, change `"localhost"` to server IP in `client.java`

## Notes

- Start server before launching any clients
- Each client requires a separate terminal
- Messages prefixed with sender name