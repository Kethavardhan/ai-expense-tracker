# AI Expense Tracker

Track expenses and ask questions about your spending, using a local AI model. No paid API is needed.

**Stack:** Java 25, Spring Boot, Spring AI, PostgreSQL, Ollama (`qwen3.5:9b`)

## Features
- Create, read, update and delete expenses
- AI spending analysis with an optional date range
- Category totals, percentages and spending days, calculated in Java
- Add expenses and query spending in plain English (tool calling)
- Input validation, consistent error responses and Swagger UI

## Architecture
```
Client -> REST Controller -> Service -> PostgreSQL
               |
               +-> AI Service -> Spring AI -> Ollama
                                    |
                                    +-> Java tools -> Service
```
The model never accesses the database directly.

## Setup
1. Install Java, Maven, PostgreSQL and Ollama.
2. In `psql postgres`, run:
   ```sql
   CREATE USER expense WITH PASSWORD 'choose-a-password';
   CREATE DATABASE expensedb OWNER expense;
   ```
3. Start the app:
   ```bash
   ollama pull qwen3.5:9b
   export DB_PASSWORD=choose-a-password
   mvn spring-boot:run
   ```

Swagger UI: http://localhost:9999/swagger-ui.html

## API (base path `/expense`)
| Method | Path | Purpose |
|---|---|---|
| POST | /create | Add an expense |
| GET | /getExpenses | List all |
| GET | /getExpense/{id} | Get one |
| GET | /getExpense/cat/{category} | Filter by category |
| PUT | /update/{id} | Update |
| DELETE | /del/{id} | Delete |
| GET | /hello | Test the API |
| GET | /ai/analyze | Overall spending analysis |
| POST | /ai/ask | Ask, with optional date range |
| POST | /ai/chat | Add or query in plain English |

## Examples
`POST /expense/create`
```json
{"title": "Lunch", "amount": 500, "category": "Food",
 "paymentMode": "UPI", "expenseDate": "2026-12-20"}
```

`POST /expense/ai/ask` (`from` and `to` are optional)
```json
{"chatData": "How many days did I spend on food, and what percentage?",
 "from": "2026-12-01", "to": "2026-12-31"}
```

`POST /expense/ai/chat`
```json
{"chatData": "I spent 250 on lunch today"}
```

## Tests
```bash
mvn test
```

## Limitations
- Single user, no authentication; for local use only
- AI replies can be wrong, so verify important figures
- Local model responses can be slow, depending on your hardware