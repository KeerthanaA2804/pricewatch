# 🛒 PriceWatch - Smart Price Drop Alert System

A full-stack web application that tracks product prices from Amazon and sends email alerts when prices drop below your target price.

## 🚀 Live Demo
- Frontend: [Coming soon]
- Backend: [Coming soon]

## 🛠️ Tech Stack
- **Frontend:** React.js, Axios, React Router
- **Backend:** Spring Boot, Spring Security, Spring Data JPA
- **Database:** MySQL
- **Authentication:** JWT (JSON Web Tokens)
- **Price Scraping:** JSoup
- **Email:** JavaMailSender (Gmail SMTP)
- **Scheduler:** Spring @Scheduled

## ✨ Features
- 🔐 User Registration & Login with JWT Authentication
- 🔗 Add any Amazon product URL to track
- 🕷️ Automatic price scraping every 6 hours
- 📧 Email alerts when price drops below target
- 📊 Price history tracking
- 🗑️ Delete products from watchlist
- 📱 Responsive UI

## 📸 Screenshots
### Login Page
![Login](screenshots/login.png)

### Dashboard
![Dashboard](screenshots/dashboard.png)

## 🏃 How to Run Locally

### Backend
```bash
cd pricewatch-backend/backend
mvn spring-boot:run
```

### Frontend
```bash
cd pricewatch-frontend
npm start
```

## 🔧 Configuration
Update `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/pricewatch_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.mail.username=YOUR_EMAIL
spring.mail.password=YOUR_APP_PASSWORD
```

## 👩‍💻 Developer
**Keerthana A**
- GitHub: [@KeerthanaA2804](https://github.com/KeerthanaA2804)
- LinkedIn: [Keerthana A](https://linkedin.com/in/keerthana-a)
