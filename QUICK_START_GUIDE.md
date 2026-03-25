# Quick Start Guide

## 🚀 Quick Deployment Steps

### Prerequisites Checklist
- [ ] JDK 8+ installed and JAVA_HOME set
- [ ] Maven installed and added to PATH
- [ ] MySQL installed and running
- [ ] Tomcat 9+ extracted

---

## 📋 EMPLOYEE MANAGEMENT SYSTEM

### Database Setup
```bash
mysql -u root -p < EmployeeManagementApp/database_setup.sql
```

### Build & Deploy
```bash
cd EmployeeManagementApp
mvn clean package
copy target\employee-app.war TOMCAT_HOME\webapps\
```

### Access
- **Home**: http://localhost:8080/employee-app
- **Search Form**: http://localhost:8080/employee-app/searchEmployee

### Test IDs
- Try searching with: 101, 102, 103, 104, 105, 106, 107, 108

---

## 👥 STUDENT REGISTRATION SYSTEM

### Database Setup
```bash
mysql -u root -p < StudentRegistrationApp/database_setup.sql
```

### Build & Deploy
```bash
cd StudentRegistrationApp
mvn clean package
copy target\student-app.war TOMCAT_HOME\webapps\
```

### Access
- **Home**: http://localhost:8080/student-app
- **Register**: http://localhost:8080/student-app/registerStudent
- **View All**: http://localhost:8080/student-app/viewStudents

---

## ⚙️ Configuration

### Database Credentials
Both applications default to:
- **Host**: localhost:3306
- **User**: root
- **Password**: root

**Update in** `src/main/java/com/.../util/DBConnection.java` if different

---

## 🔧 Tomcat Startup

**Windows:**
```batch
TOMCAT_HOME\bin\startup.bat
```

**Linux/Mac:**
```bash
TOMCAT_HOME/bin/startup.sh
```

**Stop Tomcat:**
```batch
TOMCAT_HOME\bin\shutdown.bat
```

---

## 📊 Database Schemas

### Employee Table
| Column | Type | Notes |
|--------|------|-------|
| emp_id | INT | Primary Key |
| emp_name | VARCHAR(100) | Not Null |
| department | VARCHAR(50) | Not Null |
| salary | DECIMAL(10,2) | Not Null |

### Student Table
| Column | Type | Notes |
|--------|------|-------|
| student_id | INT | Auto Increment |
| student_name | VARCHAR(100) | Not Null |
| email | VARCHAR(100) | Unique |
| phone_number | VARCHAR(15) | Not Null |
| date_of_birth | DATE | Not Null |
| gender | ENUM | Male/Female/Other |
| address | VARCHAR(255) | Not Null |
| course | VARCHAR(50) | Not Null |
| registration_date | TIMESTAMP | Auto Generated |

---

## 💡 Key Features

### Employee Management
✓ Search employees by ID
✓ Display formatted employee details
✓ JDBC database connectivity
✓ Error handling and validation
✓ Professional UI

### Student Registration
✓ Register new students
✓ View all registered students
✓ Email validation (no duplicates)
✓ Auto-generated student ID
✓ Registration timestamp tracking
✓ Responsive web interface

---

## 🐛 Common Issues

| Problem | Solution |
|---------|----------|
| Connection refused | Check MySQL is running |
| 404 Not Found | Verify WAR deployed to webapps/ |
| Class not found | Run `mvn clean package` again |
| Port 8080 in use | Change port in TOMCAT_HOME/conf/server.xml |
| Build fails | Ensure JAVA_HOME is set correctly |

---

## 📁 Project Structure

```
EmployeeManagementApp/
├── src/main/java/com/employee/servlet/
│   └── EmployeeSearchServlet.java
├── src/main/java/com/employee/util/
│   └── DBConnection.java
├── src/main/webapp/
│   ├── index.html
│   └── WEB-INF/web.xml
├── pom.xml
└── database_setup.sql

StudentRegistrationApp/
├── src/main/java/com/student/servlet/
│   ├── StudentRegistrationServlet.java
│   └── ViewStudentsServlet.java
├── src/main/java/com/student/util/
│   └── DBConnection.java
├── src/main/webapp/
│   ├── index.html
│   └── WEB-INF/web.xml
├── pom.xml
└── database_setup.sql
```

---

## ✅ Verification Checklist

- [ ] Databases created (company_db, student_db)
- [ ] Sample data inserted
- [ ] DBConnection credentials updated
- [ ] Both projects built successfully with Maven
- [ ] WAR files generated in target/ directories
- [ ] WAR files copied to Tomcat webapps/
- [ ] Tomcat started successfully
- [ ] Both applications accessible at http://localhost:8080/
- [ ] Employee search works with valid IDs
- [ ] Student registration accepts form submissions
- [ ] Student view page displays all records

---

## 📞 Next Steps

1. Review [SETUP_AND_DEPLOYMENT_GUIDE.md](SETUP_AND_DEPLOYMENT_GUIDE.md) for detailed instructions
2. Follow the step-by-step guide for complete setup
3. Test applications thoroughly
4. Customize styling and features as needed

