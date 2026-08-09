# OJX – Online Judge (Basic Version)

A simplified starting version of OJX: register/login, browse coding problems, write code, and submit it for a verdict. Built with Spring Boot + MongoDB on the backend and React on the frontend.

This is the **basic/demo scope** — enough to run locally and push to GitHub. It intentionally leaves out Docker-based sandboxed execution, AI features, and the leaderboard so it's simple to get running; see "What's not included yet" below.

## Tech Stack

- **Backend:** Java 17, Spring Boot 3.5, Spring Security, Spring Data MongoDB, JWT (jjwt), Maven
- **Frontend:** React, React Router, Axios
- **Database:** MongoDB (local or MongoDB Atlas)

## Project Structure

```
OJX-Online-Judge/
  backend/     -> Spring Boot REST API
  frontend/    -> React app
  .env.example -> sample environment variables
```

## Features Included

- User registration & login (JWT, BCrypt password hashing)
- Role-based authorization (USER / ADMIN) enforced via Spring Security
- Problem CRUD (admins create/edit/delete, users browse/search/filter)
- Public vs hidden test cases (hidden ones are stripped from user-facing responses)
- Submission flow: Run (sample tests) vs Submit (all tests)
- User stats: problems solved, total/accepted submissions, acceptance rate
- Global exception handling with consistent JSON error responses

## What's Not Included Yet

- **Real code execution.** `JudgeService` is a clearly-marked mock — it does not compile or run submitted code. Wiring this up to Docker containers per language (Java/Python/C++) is the next big phase.
- Monaco Editor (currently a plain `<textarea>` — swap it in later for syntax highlighting)
- AI code review / hints
- Leaderboard
- Admin panel UI (the API supports problem CRUD, but there's no admin screen yet)

## Getting Started

### 1. Backend

Requirements: Java 17+, Maven, a MongoDB instance (local or Atlas).

```bash
cd backend
cp ../.env.example .env   # then fill in real values, or export as environment variables
```

Set these environment variables before running (or edit `application.properties` directly):

- `MONGODB_URI`
- `JWT_SECRET`
- `CORS_ALLOWED_ORIGINS` (default `http://localhost:3000`)

Run it:

```bash
mvn spring-boot:run
```

Backend runs on **http://localhost:9001**. Check `GET /api/health` to confirm it's up.

### 2. Frontend

```bash
cd frontend
npm install
npm start
```

Frontend runs on **http://localhost:3000**. It talks to the API at `http://localhost:9001/api` by default (override with `REACT_APP_API_URL`).

### 3. Try it out

1. Register a user at `/register`
2. To test problem creation, manually flip that user's `role` to `ADMIN` in MongoDB (no admin UI yet), then use a tool like Postman to `POST /api/problems`
3. Log in as a normal user, browse `/problems`, open one, write anything in the editor, and hit Run/Submit — you'll get a (mock) verdict

## Sample `POST /api/problems` body

```json
{
  "title": "Two Sum",
  "description": "Given an array of integers, return indices of the two numbers that add up to a target.",
  "difficulty": "EASY",
  "tags": ["array", "hash-map"],
  "constraints": "2 <= nums.length <= 10^4",
  "inputFormat": "First line: array. Second line: target.",
  "outputFormat": "Two indices",
  "starterCode": "// write your solution here",
  "testCases": [
    { "input": "[2,7,11,15], 9", "expectedOutput": "[0,1]", "hidden": false },
    { "input": "[3,2,4], 6", "expectedOutput": "[1,2]", "hidden": true }
  ]
}
```

## API Overview

| Method | Endpoint | Auth | Description |
|---|---|---|---|
| POST | /api/auth/register | Public | Register a user |
| POST | /api/auth/login | Public | Log in, get JWT |
| GET | /api/problems | Public | List problems (filter by difficulty/tag/search) |
| GET | /api/problems/{id} | Public | Get a problem (hidden tests stripped) |
| POST | /api/problems | ADMIN | Create a problem |
| PUT | /api/problems/{id} | ADMIN | Update a problem |
| DELETE | /api/problems/{id} | ADMIN | Delete a problem |
| POST | /api/submissions | USER | Submit code (Run or Submit) |
| GET | /api/submissions/{id} | USER | Get a submission result |
| GET | /api/submissions/my | USER | Your submission history |
| GET | /api/users/me | USER | Current user profile |
| GET | /api/users/{id}/stats | USER | User statistics |

## Next Steps (Roadmap)

1. Replace `JudgeService` with a real Docker-based execution service (compile + run against test cases, enforce time/memory limits)
2. Add Monaco Editor to the frontend
3. Build the admin panel UI
4. Add AI code review / hints
5. Add leaderboard
6. Add unit/integration tests (JUnit + Mockito)
7. Dockerize (backend, frontend, execution-service) + docker-compose
8. Deploy (frontend → Vercel/Netlify, backend → Render/AWS, DB → MongoDB Atlas)
