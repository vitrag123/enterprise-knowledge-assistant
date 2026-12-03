# Enterprise Knowledge Assistant

A Java 17 + Spring Boot + React document assistant with JWT authentication, PostgreSQL persistence, Spring AI RAG, OpenAI embeddings, pgvector similarity search, Docker Compose and JUnit/Mockito tests.

## Run
1. Export `OPENAI_API_KEY` and `JWT_SECRET` (use a random secret at least 32 characters long).
2. Run `docker compose up --build` from the project root. This starts PostgreSQL/pgvector, the Spring Boot API and the React frontend.
3. Open `http://localhost:3000`, register, upload a PDF/DOCX/TXT, and ask questions.
4. To run tests locally: `cd backend && mvn test`. For local development without Docker, start PostgreSQL separately, run `mvn spring-boot:run` in `backend`, then `npm install && npm run dev` in `frontend`.

Local-only DB credentials are in `application.yml` and `docker-compose.yml`; change them for deployment. Never commit secrets or private documents.

## API
- `POST /api/auth/register` and `/api/auth/login` — email/password, returns JWT
- `POST /api/documents` — multipart `file`, requires Bearer token
- `GET /api/documents` — authenticated user's documents
- `POST /api/chat` — `{ "question": "..." }`, requires Bearer token

## How RAG works
Apache Tika extracts text; the backend splits it into overlapping chunks; Spring AI generates embeddings and stores vectors in pgvector with owner/document metadata; the chat endpoint performs similarity search filtered to the authenticated owner and sends retrieved context to the chat model. Answers include source filenames.

This is an educational MVP, not production-ready. Add refresh-token rotation, robust file scanning/validation, vector/document deletion lifecycle, database migrations, rate limiting, observability and deployment secrets management before production. Verify AI responses; prompt instructions cannot guarantee zero hallucinations.
