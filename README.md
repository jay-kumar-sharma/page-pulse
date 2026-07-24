# 🚀 Page Pulse

A modern web application that analyzes a website and generates a quick SEO & performance report.

This project was developed as part of the **Digital Heroes Software Development Internship Qualification Task**.

---

## 📸 Project Preview

> Add screenshots of your application here after deployment.

Example:

- Home Page
- Audit Report
- Error Handling

---

## ✨ Features

- 🌐 Analyze any public website
- ⚡ Measure HTTP response time
- 📄 Extract page title
- 📝 Extract meta description
- 📌 Count H1 tags
- 🖼 Detect images missing ALT attributes
- 📚 Calculate approximate word count
- ❌ Invalid URL handling
- ⏳ Timeout handling
- 📄 Non-HTML response validation
- 📖 Swagger API Documentation
- 🧪 Basic Unit Testing

---

# 🛠 Tech Stack

## Frontend

- React.js
- Vite
- Axios
- CSS3

## Backend

- Java 21+ (or your installed version)
- Spring Boot
- Jsoup
- Spring Web
- Spring Validation
- Springdoc OpenAPI (Swagger)

---

# 📂 Project Structure

```
page-pulse
│
├── backend
│   ├── controller
│   ├── service
│   ├── dto
│   ├── exception
│   ├── config
│   └── util
│
├── frontend
│   ├── components
│   ├── services
│   ├── App.jsx
│   └── App.css
│
└── README.md
```

---

# ⚙️ Installation

## Clone Repository

```bash
git clone https://github.com/your-username/page-pulse.git
```

---

## Backend Setup

```bash
cd backend
```

Run:

```bash
./mvnw spring-boot:run
```

Backend runs at

```
http://localhost:8080
```

---

## Frontend Setup

```bash
cd frontend
```

Install dependencies

```bash
npm install
```

Start the development server

```bash
npm run dev
```

Frontend runs at

```
http://localhost:5173
```

---

# 📡 API Endpoint

## Analyze Website

### Request

```
POST /api/v1/audit
```

### Request Body

```json
{
  "url": "https://example.com"
}
```

### Success Response

```json
{
  "status": 200,
  "responseTime": 168,
  "title": "Example Domain",
  "metaDescription": "No Meta Description",
  "h1Count": 1,
  "missingAltImages": 0,
  "wordCount": 19
}
```

---

# ❌ Error Response

```json
{
  "message": "Invalid URL."
}
```

---

# 🧪 Testing

The project includes:

- Spring Boot Context Test
- Exception Tests
- Manual API Testing using Postman

---

# 📖 Swagger Documentation

```
http://localhost:8080/swagger-ui/index.html
```

---

# 🚀 Future Improvements

- Authentication
- SEO Score Calculation
- Lighthouse Integration
- PDF Report Download
- Website History
- Dark Mode
- Export Report

---

# 👨‍💻 Author

**Jay Kumar Sharma**

- GitHub: https://github.com/your-github-username
- LinkedIn: https://linkedin.com/in/your-linkedin-profile

---

# 📜 License

This project was created for educational and internship evaluation purposes.