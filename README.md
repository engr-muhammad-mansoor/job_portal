# Job Portal Application

A comprehensive RESTful Job Portal application built with Spring Boot, providing a platform for job seekers and companies to connect. The application supports user registration, job posting, candidate search, interview management, feedback systems, and more.

## 🚀 Features

### User Features
- **User Registration & Authentication**: Secure user registration and login with JWT token-based authentication
- **Profile Management**: Add and manage user skills, candidate summaries, and profiles
- **Job Application**: Browse and apply for jobs posted by companies
- **Interview Management**: Create interview rounds, add questions, and manage interview processes
- **Invite System**: Receive and respond to interview invites from companies
- **Feedback System**: Request and view feedback from interviews

### Company Features
- **Company Registration**: Register new companies with admin users
- **User Management**: Add and manage company users with different roles
- **Job Posting**: Post new job openings with detailed descriptions
- **Candidate Search**: Search for candidates based on skills and qualifications
- **Invite Management**: Send interview invites to candidates
- **Job Management**: View and manage posted jobs

### Security Features
- JWT (JSON Web Token) based authentication
- Password encryption using BCrypt
- Role-based access control (User and Company roles)
- Secure API endpoints with authentication filters
- CORS configuration for cross-origin requests

## 🛠️ Tech Stack

- **Framework**: Spring Boot 2.7.10
- **Java Version**: 11
- **Database**: MySQL
- **ORM**: Spring Data JPA / Hibernate
- **Security**: Spring Security with JWT
- **API Documentation**: Swagger/SpringFox
- **Email Service**: Spring Mail (SMTP)
- **Build Tool**: Maven
- **Lombok**: For reducing boilerplate code

## 📋 Prerequisites

Before running this application, ensure you have the following installed:

- **Java Development Kit (JDK)**: Version 11 or higher
- **Maven**: Version 3.6 or higher
- **MySQL**: Version 5.7 or higher (or MySQL 8.0)
- **IDE**: IntelliJ IDEA, Eclipse, or VS Code (optional but recommended)

## 🔧 Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/engr-muhammad-mansoor/job_portal.git
cd job_portal
```

### 2. Database Setup

1. Create a MySQL database:
```sql
CREATE DATABASE job_portal_db;
```

2. Update the database configuration in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/job_portal_db
spring.datasource.username=your_database_username
spring.datasource.password=your_database_password
```

### 3. Email Configuration (Optional)

To enable email functionality, update the email settings in `application.properties`:

```properties
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
```

**Note**: For Gmail, you'll need to generate an App Password instead of using your regular password.

### 4. Build the Project

```bash
mvn clean install
```

### 5. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8082`

## 📚 API Endpoints

### Authentication Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/signup` | Register a new user (regular user or company admin) |
| POST | `/login` | User login and get JWT token |

### User Endpoints (Base URL: `/user`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/add/skill` | Add skills to user profile |
| POST | `/add/summary` | Add candidate summary/profile |
| POST | `/add/question` | Add interview questions |
| POST | `/add/round` | Create interview round |
| POST | `/view/summary` | View application summaries |
| POST | `/view/question` | View interview questions |
| POST | `/view/round` | View list of interview rounds |
| POST | `/view/UserSkill` | View user skills |
| POST | `/view/invite` | View interview invites |
| PUT | `/invite/response` | Respond to interview invite |
| POST | `/send/feedback` | Request feedback |
| POST | `/view/feedback` | View feedback |

### Company Endpoints (Base URL: `/company`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/add/user` | Add company user |
| POST | `/view/user` | View company users |
| POST | `/postjob` | Post a new job |
| POST | `/view/postjob` | View posted jobs |
| POST | `/search/user` | Search for candidates |
| POST | `/send/invite` | Send interview invite to candidate |

### Feedback Endpoints (Base URL: `/feedback`)

| Method | Endpoint | Description |
|--------|----------|-------------|
| PUT | `/response` | Submit feedback response |

## 🔐 Authentication

Most endpoints require JWT authentication. After logging in, include the token in the Authorization header:

```
Authorization: Bearer <your_jwt_token>
```

Public endpoints (no authentication required):
- `/signup`
- `/login`
- `/feedback/**`
- Swagger documentation endpoints

## 📊 Database Schema

The application uses the following main entities:

- **User**: Stores user information (candidates and company users)
- **Company**: Company details
- **Job**: Job postings
- **PostJob**: Job applications by candidates
- **Candidate**: Candidate applications and profiles
- **Invite**: Interview invites
- **Round**: Interview rounds
- **InterviewQuestion**: Interview questions
- **Feedback**: Interview feedback
- **UserSkill**: User skills
- **Role**: User roles (User, Company)

## 🔑 Configuration

Key configuration properties in `application.properties`:

```properties
# Server Configuration
server.port=8082

# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/job_portal_db
spring.datasource.username=your_database_username
spring.datasource.password=your_database_password
spring.jpa.hibernate.ddl-auto=update

# Email Configuration
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
```

## 📝 API Documentation

Once the application is running, you can access the Swagger API documentation at:

```
http://localhost:8082/swagger-ui/index.html
```

## 🏗️ Project Structure

```
JobPortal/
├── src/
│   ├── main/
│   │   ├── java/com/example/JobPortal/
│   │   │   ├── configuration/       # Security and app configuration
│   │   │   ├── controller/          # REST controllers
│   │   │   ├── entity/              # JPA entities
│   │   │   ├── model/               # DTOs and request/response models
│   │   │   ├── repository/          # JPA repositories
│   │   │   ├── Security/            # JWT security components
│   │   │   └── service/             # Business logic
│   │   └── resources/
│   │       └── application.properties
│   └── test/                        # Test files
├── pom.xml                          # Maven dependencies
└── README.md
```

## 🎯 Usage Examples

### Register a User

```json
POST /signup
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "password": "password123"
}
```

### Register a Company

```json
POST /signup
{
  "firstName": "Jane",
  "lastName": "Smith",
  "email": "jane@company.com",
  "password": "password123",
  "companyName": "Tech Corp"
}
```

### Login

```json
POST /login
{
  "email": "john.doe@example.com",
  "password": "password123"
}
```

Response includes JWT token for authenticated requests.

## 🧪 Testing

Run tests using Maven:

```bash
mvn test
```

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📄 License

This project is open source and available under the MIT License.

## 👤 Author

**Your Name**
- GitHub: [@engr-muhammad-mansoor](https://github.com/engr-muhammad-mansoor)
- LinkedIn: [engr-m-mansoor](https://www.linkedin.com/in/engr-m-mansoor)

## 🙏 Acknowledgments

- Spring Boot community
- All contributors and testers

---

**Note**: Remember to update the database credentials and email configuration before running the application in your local environment.

