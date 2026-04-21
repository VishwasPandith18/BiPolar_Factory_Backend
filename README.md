# Bipolar Factory — Full Stack Web Application

> _"Built in the space between order and chaos."_

A visually striking, full-stack digital agency website inspired by Bipolar Factory's bold, unconventional brand identity. The design balances contrasting themes — minimal vs chaotic, dark vs light, structured vs experimental.

---

## Tech Stack

| Layer      | Technology                          |
|------------|-------------------------------------|
| Frontend   | React 18 + Vite                     |
| Backend    | Java 17 + Spring Boot 3.2           |
| Database   | MongoDB 6+                          |
| Styling    | Pure CSS-in-JS (no external UI lib) |
| Fonts      | Space Grotesk + DM Sans (Google)    |

---

## Project Structure

```
bipolar-factory/
├── bipolar-factory-frontend/          # React app (Vite)
│   ├── public/
│   │   └── favicon.svg
│   ├── src/
│   │   ├── App.jsx                    # All components (single-file architecture)
│   │   └── main.jsx                   # React entry point
│   ├── index.html
│   ├── vite.config.js
│   └── package.json
│
└── bipolar-factory-backend/           # Spring Boot API
    ├── src/main/java/com/bipolarfactory/
    │   ├── BipolarFactoryApplication.java
    │   ├── config/
    │   │   └── CorsConfig.java
    │   ├── controller/
    │   │   ├── ContactController.java
    │   │   └── ProjectController.java
    │   ├── dto/
    │   │   ├── ApiResponse.java
    │   │   └── ContactRequest.java
    │   ├── exception/
    │   │   └── GlobalExceptionHandler.java
    │   ├── model/
    │   │   ├── ContactMessage.java
    │   │   └── Project.java
    │   ├── repository/
    │   │   ├── ContactMessageRepository.java
    │   │   └── ProjectRepository.java
    │   └── service/
    │       ├── ContactService.java
    │       └── ProjectService.java
    ├── src/main/resources/
    │   └── application.properties
    └── pom.xml
```

---

## Prerequisites

Make sure you have the following installed:

- **Node.js** v18+ and npm v9+  
  → https://nodejs.org/
- **Java 17+** (OpenJDK or Oracle JDK)  
  → https://adoptium.net/
- **Maven 3.8+**  
  → https://maven.apache.org/download.cgi
- **MongoDB 6+** (Community Edition)  
  → https://www.mongodb.com/try/download/community

---

## Getting Started

### Step 1 — Start MongoDB

**macOS (Homebrew):**
```bash
brew services start mongodb-community
```

**Ubuntu/Linux:**
```bash
sudo systemctl start mongod
```

**Windows:**
```bash
net start MongoDB
```

**Verify MongoDB is running:**
```bash
mongosh --eval "db.adminCommand('ping')"
# Expected: { ok: 1 }
```

---

### Step 2 — Start the Backend

```bash
cd bipolar-factory-backend

# Build and run with Maven
mvn spring-boot:run
```

Or build the JAR and run it:
```bash
mvn clean package -DskipTests
java -jar target/bipolar-factory-backend-1.0.0.jar
```

**Verify backend is running:**
```bash
curl http://localhost:8080/api/projects
# Should return JSON with project data
```

The backend will:
- Start on **port 8080**
- Connect to MongoDB at `mongodb://localhost:27017/bipolarfactory`
- Auto-seed 6 sample projects on first launch
- Expose REST APIs at `/api/projects` and `/api/contact`

---

### Step 3 — Start the Frontend

Open a new terminal:

```bash
cd bipolar-factory-frontend

# Install dependencies
npm install

# Start development server
npm run dev
```

The frontend will start at **http://localhost:5173**

---

## REST API Reference

### Projects

| Method | Endpoint                  | Description                    |
|--------|---------------------------|--------------------------------|
| GET    | `/api/projects`           | Get all projects               |
| GET    | `/api/projects?category=Branding` | Filter by category    |
| GET    | `/api/projects/featured`  | Get featured projects only     |
| GET    | `/api/projects/{id}`      | Get project by ID              |

**Example Response:**
```json
{
  "success": true,
  "message": "Projects fetched",
  "data": [
    {
      "id": "...",
      "title": "Neural Flux",
      "shortDescription": "AI-powered real-time data intelligence platform",
      "category": "AI & ML",
      "year": "2024",
      "tags": ["AI", "ML", "Python"],
      "accentColor": "#FF2D55",
      "featured": true
    }
  ],
  "timestamp": "2025-01-01T12:00:00"
}
```

### Contact

| Method | Endpoint                          | Description                  |
|--------|-----------------------------------|------------------------------|
| POST   | `/api/contact/submit`             | Submit a contact message     |
| GET    | `/api/contact/submissions`        | Get all submissions          |
| GET    | `/api/contact/submissions/new`    | Get new (unread) submissions |
| GET    | `/api/contact/submissions/count`  | Count of new submissions     |

**Contact Request Body:**
```json
{
  "name": "Riya Sharma",
  "email": "riya@company.com",
  "company": "Acme Corp",
  "service": "Digital Engineering",
  "message": "We'd love to discuss a potential project..."
}
```

**Validation Rules:**
- `name` — required, 2–100 characters
- `email` — required, valid email format
- `message` — required, 10–2000 characters
- `company` and `service` — optional

---

## Features

### Frontend
- **Dark / Light mode toggle** — smooth transition, persisted per session
- **Custom cursor** — magnetic red dot with hover expansion
- **Animated hero section** — rotating headline words, background grid, radial glows
- **Scroll-based animations** — sections fade in via IntersectionObserver
- **Services grid** — hover-activated accent colors per card
- **Portfolio grid** — live API data with category filtering, graceful fallback to demo data
- **Testimonials section** — staggered card reveal
- **Contact form** — client-side + server-side validation, live error states
- **Responsive design** — fluid typography, adaptive grid layouts
- **Loading skeletons** — shimmer animation while API data loads

### Backend
- **MVC architecture** — Controllers → Services → Repositories
- **Global exception handler** — consistent error format across all endpoints
- **Bean validation** — `@Valid` + `@NotBlank`, `@Email`, `@Size` annotations
- **CORS configured** — allows `localhost:3000` and `localhost:5173`
- **Auto data seeding** — 6 realistic projects seeded on first run via `@PostConstruct`
- **MongoDB integration** — Spring Data MongoDB repositories
- **Structured API responses** — generic `ApiResponse<T>` wrapper

---

## Configuration

### Backend (`application.properties`)
```properties
server.port=8080
spring.data.mongodb.uri=mongodb://localhost:27017/bipolarfactory
app.cors.allowed-origins=http://localhost:3000,http://localhost:5173
```

### Custom MongoDB URI
If your MongoDB requires authentication:
```properties
spring.data.mongodb.uri=mongodb://username:password@localhost:27017/bipolarfactory
```

### Environment-specific overrides
You can override any property via environment variables:
```bash
SPRING_DATA_MONGODB_URI=mongodb://prod-host:27017/bipolarfactory \
  java -jar target/bipolar-factory-backend-1.0.0.jar
```

---

## Production Build

### Frontend
```bash
cd bipolar-factory-frontend
npm run build
# Output: dist/ folder — deploy to Vercel, Netlify, or any static host
```

### Backend
```bash
cd bipolar-factory-backend
mvn clean package -DskipTests
# Output: target/bipolar-factory-backend-1.0.0.jar
# Deploy to any server with Java 17+ and MongoDB access
```

---

## Offline / Demo Mode

If the backend is not running, the frontend gracefully degrades:
- Projects section shows hardcoded demo data with a warning banner
- Contact form shows a "Demo mode" success message instead of an API error
- All UI interactions, animations, and navigation remain fully functional

---

## Design System

| Token            | Value                     |
|------------------|---------------------------|
| Primary accent   | `#FF2D55` (Electric Red)  |
| Secondary accent | `#5E5CE6` (Deep Violet)   |
| Tertiary accent  | `#FF9F0A` (Amber)         |
| Dark background  | `#08080c`                 |
| Light background | `#fafaf8`                 |
| Display font     | Space Grotesk (700, 800)  |
| Body font        | DM Sans (400, 500)        |

---

## Troubleshooting

**MongoDB connection refused:**
```bash
# Check if mongod is running
ps aux | grep mongod

# Start it manually
mongod --dbpath /usr/local/var/mongodb
```

**Port 8080 already in use:**
```bash
# Find the process
lsof -i :8080

# Kill it or change port in application.properties:
server.port=9090
```

**Frontend can't reach backend (CORS errors):**
- Ensure the backend is running on port 8080
- The Vite dev server proxies `/api` requests automatically
- Check `vite.config.js` proxy settings match your backend port

**Maven build fails:**
```bash
# Ensure Java 17+ is active
java -version

# Force re-download dependencies
mvn clean install -U
```

---

## License

MIT — Build freely, break things boldly.

---

_Made with obsessive craft by Bipolar Factory._
