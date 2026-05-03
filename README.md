# 🎓 Smart Campus EMS — Full Stack Project

## Overview
A complete **Smart Campus Event Management System** with:
- **Frontend**: HTML5, CSS3, Vanilla JavaScript
- **Backend**: Spring Boot 3.x (Java 17)
- **Database**: MySQL 8.x
- **Innovation Modules**: OTP Email Verification, QR Code Ticketing, Interactive Maps (Leaflet), AI Chatbot, JWT Auth

---

## 📁 Project Structure
```
smart-campus-ems/
├── frontend/               # HTML/CSS/JS Frontend
│   ├── index.html          # Landing page
│   ├── css/main.css        # Global styles
│   ├── js/
│   │   ├── api.js          # API service layer
│   │   ├── auth.js         # Auth state management
│   │   ├── chatbot.js      # Chatbot logic
│   │   └── main.js         # Page-specific JS
│   └── pages/
│       ├── login.html
│       ├── register.html   # With OTP verification
│       ├── events.html     # Event listing with search/filter
│       ├── event-detail.html # Event detail + map + QR + feedback
│       ├── dashboard.html
│       ├── my-events.html  # QR ticket viewer
│       ├── venues.html     # Interactive map
│       ├── announcements.html
│       ├── admin.html      # Full admin panel
│       └── forgot-password.html
├── backend/                # Spring Boot Application
│   ├── pom.xml
│   └── src/main/java/com/campus/ems/
│       ├── SmartCampusEmsApplication.java
│       ├── model/          # JPA Entities
│       ├── repository/     # Spring Data JPA
│       ├── controller/     # REST Controllers
│       ├── service/        # Business Logic (Email, OTP, QR, Notifications)
│       ├── security/       # JWT Utils
│       └── config/         # Security, CORS config
└── database/
    └── schema.sql          # Full DB schema + seed data
```

---

## 🚀 Deployment Guide

### Step 1: Database Setup
```sql
-- Login to MySQL and run:
mysql -u root -p
source /path/to/smart-campus-ems/database/schema.sql
```

### Step 2: Backend Configuration
Edit `backend/src/main/resources/application.properties`:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

# Gmail SMTP for OTP
spring.mail.username=your_email@gmail.com
spring.mail.password=your_gmail_app_password
```

**Gmail App Password Setup:**
1. Go to [Google Account Settings](https://myaccount.google.com)
2. Security → 2-Step Verification → App Passwords
3. Generate password for "Mail"
4. Use that as `spring.mail.password`

### Step 3: Build & Run Backend
```bash
cd backend
mvn clean install -DskipTests
mvn spring-boot:run
# OR run the JAR:
java -jar target/smart-campus-ems-1.0.0.jar
```
Backend runs on: **http://localhost:8080/api**

### Step 4: Run Frontend
Option A — Simple (VS Code Live Server):
1. Install **Live Server** extension in VS Code
2. Open `frontend/index.html`
3. Right-click → "Open with Live Server"
4. Runs on: **http://127.0.0.1:5500**

Option B — Python HTTP Server:
```bash
cd frontend
python -m http.server 5500
```
Open: **http://localhost:5500**

---

## 🔑 Default Login Credentials
| Role | Email | Password |
|------|-------|----------|
| Admin | admin@campus.edu | password123 |
| Faculty | faculty@campus.edu | password123 |
| Student | student@campus.edu | password123 |

---

## ✨ Innovation Modules

### 1. 📧 OTP Email Verification
- 6-digit OTP sent via Gmail SMTP on registration
- 10-minute expiry with countdown timer
- Auto-advances OTP inputs, paste support
- Also used for password reset flow

### 2. 📲 QR Code Ticketing
- Auto-generated QR codes on event registration
- Encoded with Ticket Number + Event + User ID
- Viewable in "My Events" with print option
- Email confirmation with ticket number

### 3. 🗺️ Interactive Maps (Leaflet.js + OpenStreetMap)
- Venues page shows all campus venues on map
- Click venue card → map zooms to that venue
- Event detail page shows event location on map
- Free, no API key required (OpenStreetMap)

### 4. 🤖 AI Chatbot
- Context-aware campus assistant
- Answers questions about events, registration, venues
- Persistent session tracking
- Available on every page

### 5. 🔐 JWT Authentication
- Stateless JWT tokens with role-based access
- ADMIN, FACULTY, STUDENT, STAFF roles
- Auto-redirect on token expiry

### 6. 📊 Admin Dashboard
- Full CRUD for Events, Users, Venues, Announcements
- Real-time statistics
- Event status management

---

## 🛠️ Tech Stack
| Layer | Technology |
|-------|-----------|
| Frontend | HTML5, CSS3, Vanilla JS, Leaflet.js |
| Backend | Spring Boot 3.2, Spring Security, Spring Data JPA |
| Database | MySQL 8.x |
| Auth | JWT (jjwt 0.11.5) |
| Email | JavaMailSender (Gmail SMTP) |
| QR Code | ZXing (Google) |
| Maps | Leaflet.js + OpenStreetMap |
| Build | Maven |

---

## 📡 API Endpoints

### Auth
| Method | URL | Description |
|--------|-----|-------------|
| POST | /api/auth/register | Register user |
| POST | /api/auth/verify-otp | Verify email OTP |
| POST | /api/auth/resend-otp | Resend OTP |
| POST | /api/auth/login | Login |
| POST | /api/auth/forgot-password | Send reset OTP |
| POST | /api/auth/reset-password | Reset password |

### Events
| Method | URL | Description |
|--------|-----|-------------|
| GET | /api/events | List events (paginated, searchable) |
| GET | /api/events/{id} | Get event details |
| POST | /api/events | Create event (ADMIN/FACULTY) |
| PUT | /api/events/{id} | Update event |
| DELETE | /api/events/{id} | Delete event (ADMIN) |
| POST | /api/events/{id}/register | Register for event |
| DELETE | /api/events/{id}/unregister | Cancel registration |
| POST | /api/events/{id}/feedback | Submit feedback |
| GET | /api/events/my-events | Get my registrations |

### Innovation APIs
| Method | URL | Description |
|--------|-----|-------------|
| POST | /api/chatbot/message | Chat with campus bot |
| GET | /api/venues | All venues with coords |
| GET | /api/notifications | User notifications |
| GET | /api/admin/dashboard-stats | Admin statistics |

---

## ⚙️ Requirements
- Java 17+
- Maven 3.8+
- MySQL 8.x
- Node.js (optional, for Live Server alternative)
- Gmail account with App Password (for OTP)
