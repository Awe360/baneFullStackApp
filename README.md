Overview
Bane is a clean, modern, and fully functional client migration tool that allows users to migrate clients from LegacyCRM to NewConnect with a single click.
This project demonstrates:

A robust Spring Boot REST API with in-memory data
A professional Vue 3 + Vuetify 3 frontend with modular architecture
Clean, and readable code adhering to best practices




Features
Core Requirements (100% Implemented)

GET /api/legacy/clients → List of legacy clients
POST /api/migrate/{id} → Migrate client (idempotent)
GET /api/new/clients → List of migrated clients
In-memory storage with proper state management
Console log on successful migration
Error handling (e.g., "already migrated")
Responsive Vuetify data tables
"Migrate" button per row
Real-time UI refresh
Success/error snackbar feedback

Bonus Features (All Included)

Dark / Light mode toggle (persistent)
Real-time search & filter on both tables
Skeleton loading states
Export to CSV (Legacy & Migrated)
Migration progress circle (% complete)


How to Run
1. Start the Backend (Spring Boot)
    - Navigate to the backend directory: `cd baneBackend`
    - Build and run the application using Maven:
      ```
      mvn clean install
      mvn spring-boot:run
      ```
    - The backend will be accessible at `http://localhost:8080`

2. Start the Frontend (Vue 3 + Vuetify 3 +vite)

cd bane_frontend
npm install
npm run dev