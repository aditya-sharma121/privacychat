# PrivyChat — Phase 1

Login and signup foundation built with React + Vite, Java 17 + Spring Boot, MySQL, Spring Security, BCrypt and JWT.

## Run locally
1. Create database: `CREATE DATABASE privychat;`
2. Backend env vars: `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, and `JWT_SECRET` (use a random secret at least 32 characters long).
3. Run backend: `cd backend && mvn spring-boot:run`.
4. Run frontend: `cd frontend && npm install && npm run dev`.
5. Frontend API defaults to `http://localhost:8080`; override with `VITE_API_BASE_URL`.

## API
- `POST /api/auth/signup`
- `POST /api/auth/login`

Passwords are stored only as BCrypt hashes. Never commit production secrets.
