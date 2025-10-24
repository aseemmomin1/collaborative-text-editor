```markdown
# Collaborative Text Editor

A simple, real-time collaborative text editor built using Java, Spring Boot, WebSocket, and Thymeleaf. This application allows multiple users to edit a document simultaneously, with real-time updates reflected across all connected instances.

## Features

- Real-time editing capabilities using WebSockets.
- Simple user interface with a text area for editing.
- Basic setup for collaborative work.

## Prerequisites

- **Java Development Kit (JDK) 17 or higher**
- **Apache Maven** for building the project.

## Setup and Installation

1. **Clone the Repository**:

   ```bash
   git clone <repository-url>
   cd collaborative-text-editor
   ```

2. **Build the Project**:

   Ensure you have Maven installed, then run:

   ```bash
   mvn clean install
   ```

3. **Run the Application**:

   Start the application with:

   ```bash
   mvn spring-boot:run
   ```

   Your application will be running at `http://localhost:8080`.

## Usage

1. Open a web browser and navigate to `http://localhost:8080`.
2. Open multiple tabs or browsers with the same URL to see how real-time collaboration works.
3. Start typing in one tab; the text should automatically appear in the others.

## File Structure

The project follows a simple structure:

```
/collaborative-text-editor
│
├── /src
│   ├── /main
│   │   ├── /java
│   │   │   └── /com
│   │   │       └── /example
│   │   │           ├── CollaborativeEditorApplication.java
│   │   │           ├── /config
│   │   │           │   └── WebSocketConfig.java
│   │   │           ├── /controller
│   │   │           │   └── SocketController.java
│   │   │           └── /model
│   │   │               └── Document.java
│   │   ├── /resources
│   │   │   ├── /templates
│   │   │   │   └── editor.html
│   │   │   └── /static
│   │   │       ├── /js
│   │   │       │   └── editor.js
│   │   │       └── /css
│   │   │           └── style.css
│   └── /test
│       └── /java
│           └── /com
│               └── /example
│                   └── CollaborativeEditorApplicationTests.java
│
├── pom.xml
└── README.md
```

## Troubleshooting

- If you encounter issues with WebSocket connections, ensure that your browser allows WebSockets and test in a different browser if necessary.
- Check for any JavaScript errors by opening the browser's developer tools (usually F12) and navigating to the Console tab.
- Ensure that all dependencies are correctly configured in the `pom.xml`.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
```