# 📚 Library Card: Java Client-Server Application

![Java](https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Sockets](https://img.shields.io/badge/Networking-Java.net-blue?style=for-the-badge)
![GUI](https://img.shields.io/badge/GUI-Java%20Swing-orange?style=for-the-badge)
![JSON](https://img.shields.io/badge/Data%20Format-JSON-lightgrey?style=for-the-badge)

A coursework project for the **"Object-Oriented Programming"** course. 
**Topic:** *Using the `java.net` library to build a client-server application.*

## 📖 About The Project

This application is a system designed for tracking read books. It is built on a classic **Client-Server architecture** using Java Sockets (`Socket`, `ServerSocket`) and multi-threading (`java.io`). Data exchange between the client and the server is implemented via the **JSON** format using the "request-response" protocol.

**The main goal** of this project was to master the `java.net` library and apply core Object-Oriented Programming (OOP) principles to create a distributed application.

## ✨ Features

The system distinguishes two roles: **Reader** and **Librarian**.

| Reader Actions | Librarian Actions |
| :--- | :--- |
| 🔹 Register and log in | 🔹 View the list of all registered users |
| 🔹 View personal account info | 🔹 View information about a specific reader (by UID) |
| 🔹 Add a newly read book | 🔹 Add a book to a specific reader's list (by UID) |
| 🔹 View the list of read books | |

> **Note:** All data is stored on the server side. The client only sends requests to retrieve or modify this data.

## 🏗 Architecture & OOP Principles

*   **Inheritance:** The base abstract class `User` is extended by `Reader` and `Librarian` classes.
*   **Polymorphism & Encapsulation:** The server uses a `ClientHandler` (implementing `Runnable`) to handle each client in a separate thread, hiding the logic from the client side.
*   **Interfaces:** The GUI heavily uses the `ActionListener` interface for event handling (button clicks).
*   **Data Transfer:** Objects are serialized into JSON strings before being sent over the network.

<details>
  <summary><b>View UML Diagrams (Click to expand)</b></summary>
  
  *(Upload your images to `docs/images/` and update the links below)*
  
  **Client Architecture:**
  ![Client UML](docs/images/UML-diagramm-client.png)
  
  **Server Architecture:**
  ![Server UML](docs/images/UML-diagramm-server.png)
</details>

## 🖥 User Interface (Java Swing)

<details>
  <summary><b>View UI Screenshots (Click to expand)</b></summary>

  *(Upload your screenshots to `docs/images/` and update the links below)*
  
  **Welcome Screen:**
  ![Welcome Screen](docs/images/welcome-screen.png)
  
  **Reader Menu:**
  ![Reader Menu](docs/images/user-menu-screen.png)
  
  **Action Confirmation:**
  ![Confirmation Screen](docs/images/confirmation-screen.png)
</details>

## 🚀 How to Run

**Prerequisites:** Make sure you have **JDK 8 or higher** installed and configured in your IDE (IntelliJ IDEA, Eclipse, etc.).

1. **Clone the repository:**
   ```bash
   git clone https://github.com/a44morningstar/library-client-server-java.git

2. **Run the Server:**
   Navigate to `src/server/LibraryServer.java` and run the `main` method.
   *The server will start and listen on port `4999`.*

3. **Run the Client:**
   Navigate to `src/client/Client.java` and run the `main` method.
   *You can run multiple instances of the client to simulate different users.*

4. **Librarian Credentials (for testing):**
   To log in as an admin, use the hardcoded credentials from the server source code:
   *   **UID:** `f000aa01-0451-4000-b000-000000000000`
   *   **Password:** `immalibrarian`

## 📑 Full Documentation

The complete coursework report (in Russian), including the technical specification, detailed algorithm descriptions, and testing results, is available here:

👉 **[Download Coursework Report (PDF)](docs/Coursework_2_year_KuzminaAA.pdf)**

## 👨‍🎓 Author

**Anastasia Kuzmina**

*   Student of group IVT 22-1
*   Ural State University of Economics (USUE)
*   Institute of Digital Technologies of Management and Information Security
*   Supervisor: M.A. Panov, PhD in Economics, Associate Professor