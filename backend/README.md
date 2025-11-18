# Quarkus Backend with SSE

This is a Quarkus-based backend application that provides Server-Sent Events (SSE) for streaming process status updates.

## Overview

The application simulates a long-running process and streams its progress in real-time using SSE. It includes:

- **ProcessResource**: REST endpoint for accessing process streams
- **ProcessService**: Service that simulates process execution with progress updates
- **ProcessStatus**: Data model representing process state

## Technologies

- Quarkus 3.7.0
- Java 17
- RESTEasy Reactive
- Jackson for JSON serialization
- SmallRye Mutiny for reactive programming

## Setup

1. Ensure you have Java 17 and Maven installed.
2. Clone the repository.
3. Run the application in development mode:

```bash
mvn quarkus:dev
```

The application will start on `http://localhost:8080`.

## API Endpoints

### GET /process/{id}/stream

Streams the status of a process with the given ID.

- **Path Parameter**: `id` (String) - The process ID
- **Response**: Server-Sent Events with JSON data containing:
  - `processId`: The process ID
  - `status`: "RUNNING" or "COMPLETED"
  - `progress`: Integer from 0 to 100

Example usage with curl:

```bash
curl -N http://localhost:8080/process/123/stream
```

This will stream updates every second until the process reaches 100% completion.

## Usage

The endpoint can be used by frontend applications to display real-time progress bars or status updates for simulated processes.
