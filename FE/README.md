# Vue Process Tracker Frontend

A Vue.js frontend application for tracking processes in real-time using Server-Sent Events (SSE).

## Features

- Real-time process status updates via SSE
- Progress tracking with visual progress bar
- Routing between Home and Process pages
- Responsive design

## Prerequisites

- Node.js (version 16 or higher)
- npm or yarn

## Setup

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd vue-frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Start the development server:
   ```bash
   npm run dev
   ```

   The application will be available at `http://localhost:5173`.

## Backend Requirements

This frontend expects a backend server running on `http://localhost:8080` that provides SSE endpoints at `/process/{id}/stream`.

The SSE stream should send JSON data in the format:
```json
{
  "status": "RUNNING",
  "progress": 50
}
```

## Usage

- Navigate to the home page to see the welcome message.
- Click on "View Process 123" to track a specific process.
- The process page will display real-time status and progress updates.

## Build for Production

```bash
npm run build
```

## Preview Production Build

```bash
npm run serve
```

## Project Structure

```
src/
├── components/
│   └── ProcessStatus.vue
├── pages/
│   ├── Home.vue
│   └── Process.vue
├── router/
│   └── index.js
├── App.vue
└── main.js
```

## Technologies Used

- Vue.js 3
- Vite
- Vue Router
