# SSE Quarkus Vue App

This is a real-time process tracking application built with Quarkus (backend) and Vue.js (frontend), demonstrating Server-Sent Events (SSE) for live updates.

## Architecture

### Backend (Quarkus)
- **Framework**: Quarkus with RESTEasy Reactive
- **Language**: Java 17
- **Key Technologies**:
  - Server-Sent Events (SSE) for real-time streaming
  - Mutiny for reactive programming
  - Jackson for JSON serialization

### Frontend (Vue.js)
- **Framework**: Vue.js 3
- **Build Tool**: Vite
- **Key Features**:
  - Real-time progress tracking
  - EventSource API for SSE consumption
  - Responsive progress bar

## Features

- Real-time process status updates via SSE
- Progress bar visualization
- Simulated process completion (10 seconds)
- Clean separation of backend and frontend

## Project Structure

```
SSE-quarkus/
├── backend/                 # Quarkus backend
│   ├── src/main/java/org/acme/
│   │   ├── ProcessResource.java    # REST endpoint for SSE
│   │   ├── ProcessService.java     # Business logic for process simulation
│   │   └── ProcessStatus.java      # Data model
│   ├── src/main/resources/
│   │   └── application.properties
│   ├── pom.xml
│   └── README.md
├── FE/                      # Vue.js frontend
│   ├── src/
│   │   ├── components/
│   │   │   └── ProcessStatus.vue   # Process tracking component
│   │   ├── pages/
│   │   │   ├── Home.vue             # Home page
│   │   │   └── Process.vue          # Process page
│   │   ├── router/
│   │   │   └── index.js             # Vue Router configuration
│   │   ├── App.vue
│   │   └── main.js
│   ├── package.json
│   ├── vite.config.js
│   └── README.md
└── README.md               # This file
```

## Setup and Running

### Prerequisites
- Java 17 or higher
- Node.js 16 or higher
- Maven 3.8 or higher

### Backend Setup

1. Navigate to the backend directory:
   ```bash
   cd backend
   ```

2. Run the Quarkus application in development mode:
   ```bash
   ./mvnw quarkus:dev
   ```

   The backend will start on `http://localhost:8080`

### Frontend Setup

1. Navigate to the frontend directory:
   ```bash
   cd FE
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Run the development server:
   ```bash
   npm run dev
   ```

   The frontend will start on `http://localhost:5173`

### Running the Application

1. Start the backend first (as above)
2. Start the frontend (as above)
3. Open `http://localhost:5173` in your browser
4. Click "View Process" to see the real-time progress tracking

## API Endpoints

### GET /process/{id}/stream
Streams process status updates via Server-Sent Events.

**Response Format:**
```json
{
  "processId": "123",
  "status": "RUNNING",
  "progress": 50
}
```

## How It Works

1. The backend simulates a process that takes 10 seconds to complete
2. Progress updates are sent every second via SSE
3. The frontend consumes these events using EventSource
4. Progress bar and status are updated in real-time
5. Connection closes automatically when process completes

## Technologies Used

- **Backend**: Quarkus, RESTEasy Reactive, Mutiny, Jackson
- **Frontend**: Vue.js 3, Vite, EventSource API
- **Communication**: Server-Sent Events (SSE)
- **Build Tools**: Maven, npm

## Development

### Backend
- Uses reactive programming with Mutiny
- SSE endpoint streams JSON data
- Process simulation with configurable duration

### Frontend
- Vue 3 Composition API
- Real-time updates without polling
- Automatic cleanup of EventSource connections

## License

This project is for demonstration purposes.
