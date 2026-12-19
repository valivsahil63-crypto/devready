# DevReady â€“ Technical Interview Preparation Platform

**DevReady** is a web-based technical interview preparation platform designed to help students prepare for technical placements through coding challenges, aptitude assessments, and performance analysis.

It provides an interactive learning environment where students can practise programming, attempt timed assessments, track their progress, and improve their technical skills.

## Features

### Student Module
- Secure user registration and login.
- Interactive coding practice.
- Support for Java, Python, and C++.
- Public and hidden test-case evaluation.
- Timed aptitude assessments.
- Multiple-choice questions with adaptive difficulty.
- Detailed session performance reports.
- Topic-wise accuracy and progress tracking.
- Practice notebook with explanations and follow-up questions.

### Admin Module
- Secure admin authentication.
- Admin dashboard and platform overview.
- User management and account status control.
- Question management.
- Coding problem management.
- Feedback management.
- Platform analytics and activity monitoring.

## Technology Stack

| Component | Technology |
|---|---|
| Frontend | React.js, Vite, JavaScript |
| Backend | Java 21, Spring Boot |
| Database | PostgreSQL |
| Security | Spring Security, JWT |
| Database Migration | Flyway |
| Code Execution | Judge0 CE |
| Build Tool | Maven |
| Version Control | Git, GitHub |

## Project Structure

```text
DevReady/
â”œâ”€â”€ backend/
â”‚   â”œâ”€â”€ src/
â”‚   â”‚   â””â”€â”€ main/
â”‚   â”‚       â”œâ”€â”€ java/
â”‚   â”‚       â””â”€â”€ resources/
â”‚   â”œâ”€â”€ .env.example
â”‚   â””â”€â”€ mvnw.cmd
â”‚
â”œâ”€â”€ frontend/
â”‚   â”œâ”€â”€ src/
â”‚   â”‚   â”œâ”€â”€ components/
â”‚   â”‚   â””â”€â”€ pages/
â”‚   â””â”€â”€ package.json
â”‚
â”œâ”€â”€ docs/
â”‚   â”œâ”€â”€ screenshots/
â”‚   â””â”€â”€ JUDGE0_SETUP.md
â”‚
â””â”€â”€ README.md
```

## Screenshots

### Coding Practice
![Coding Practice](docs/screenshots/coding-round.png)

### Aptitude Assessment
![Aptitude Assessment](docs/screenshots/aptitude-round.png)

### Performance Report
![Performance Report](docs/screenshots/session-report.png)

### Practice Notebook
![Practice Notebook](docs/screenshots/practice-notebook.png)

### Topic Progress
![Topic Progress](docs/screenshots/topic-progress.png)

## Prerequisites

Install the following before setting up the project:

- Java JDK 21
- Node.js and npm
- PostgreSQL
- Git
- Docker (required for the local Judge0 setup)

## Installation Guide

### 1. Clone the Repository

```bash
git clone https://github.com/Rudrx17/devready.git
cd devready
```

### 2. Configure the Database

Create a PostgreSQL user and databases:

```sql
CREATE USER devready WITH PASSWORD 'your_password';

CREATE DATABASE devready OWNER devready;

CREATE DATABASE devready_test OWNER devready;
```

Use your own secure password.

### 3. Configure Backend Environment

Open the backend folder:

```powershell
cd backend
```

Create the environment file:

```powershell
Copy-Item .env.example .env
```

Update the database credentials and other required settings inside `backend/.env`.

Keep your actual `.env` file private. Never commit passwords, tokens, or secret keys to GitHub.

### 4. Install Frontend Dependencies

Open another terminal from the project root:

```powershell
cd frontend
npm.cmd ci
```

## Running the Application

Start the backend and frontend in separate terminals.

### Backend

```powershell
cd backend
.\mvnw.cmd spring-boot:run
```

### Frontend

```powershell
cd frontend
npm.cmd run dev
```

Open the local frontend URL displayed in the terminal.

The application uses the backend and frontend ports configured in the project. If a default port is already occupied, the development server may use another available port.

## Judge0 Code Execution Setup

DevReady integrates Judge0 CE to compile and execute coding submissions.

For the detailed installation, configuration, startup, and troubleshooting instructions, see:

**[Judge0 CE Setup Guide](docs/JUDGE0_SETUP.md)**

A running Judge0-compatible service is required for coding execution. Other practice features can operate independently.

## Testing

### Backend Tests

```powershell
cd backend
.\mvnw.cmd test
```

### Frontend Build

```powershell
cd frontend
npm.cmd run build
```

## Contributing

Contributions are welcome!

1. Fork this repository.
2. Create a new branch for your changes.
3. Make and test your changes.
4. Commit and push your changes.
5. Submit a Pull Request.

## Security

- Do not upload `.env` files.
- Never expose database passwords or JWT secrets.
- Use your own local environment configuration.
- Configure production services securely before deployment.

## Project Information

**Project Name:** DevReady

**Project Type:** Final-Year Academic Project

**Domain:** Technical Interview Preparation and Assessment Platform

**Repository:** [GitHub â€“ DevReady](https://github.com/Rudrx17/devready)