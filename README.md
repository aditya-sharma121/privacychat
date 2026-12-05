# PrivyChat

Phase 1: Login and Signup foundation.

## Stack
- Frontend: React + Vite
- Backend: Java 17, Spring Boot, Spring Security
- Database: MySQL
- Password storage: BCrypt
- Login response: JWT

## Run locally
1. Create a MySQL database: `CREATE DATABASE privychat;`
2. Backend: set `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, and a strong `JWT_SECRET`; then run `cd backend && mvn spring-boot:run`.
3. Frontend: run `cd frontend && npm install && npm run dev`.
4. Open the Vite URL (usually http://localhost:5173).

The frontend API URL defaults to `http://localhost:8080`; override with `VITE_API_BASE_URL`.

## API
- `POST /api/auth/signup`
- `POST /api/auth/login`

Passwords are BCrypt-hashed and are never stored in plain text. Never commit real credentials or production secrets.
