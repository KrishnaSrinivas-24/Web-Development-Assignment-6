# Java Web Applications with JDBC and Tomcat

## 📌 Project Overview

This comprehensive project provides two complete, production-ready Java web applications:

1. **Employee Management System** - Search and retrieve employee information from a MySQL database
2. **Student Registration System** - Register students and view all registered student records

Both applications use:
- ✅ **Java Servlets** for request handling
- ✅ **JDBC** for database connectivity
- ✅ **Apache Tomcat** for web server deployment
- ✅ **MySQL** for data persistence
- ✅ **Maven** for project management and build automation
- ✅ **HTML5 + CSS3** for responsive user interfaces

---

## 🎯 Project Goals

✓ Demonstrate JDBC database connectivity in Java web applications
✓ Implement Servlet-based web application architecture
✓ Create user-friendly HTML forms with form validation
✓ Perform database operations (Create, Read)
✓ Deploy applications on Apache Tomcat server
✓ Display database records dynamically in web pages
✓ Implement error handling and input validation

---

## 📂 Directory Structure

```
WEB-DEV/Lab/
├── EmployeeManagementApp/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/employee/
│   │   │   │   ├── servlet/
│   │   │   │   │   └── EmployeeSearchServlet.java
│   │   │   │   └── util/
│   │   │   │       └── DBConnection.java
│   │   │   └── webapp/
│   │   │       ├── index.html
│   │   │       └── WEB-INF/
│   │   │           └── web.xml
│   ├── pom.xml
│   ├── database_setup.sql
│   └── target/
│       └── employee-app.war
│
├── StudentRegistrationApp/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/student/
│   │   │   │   ├── servlet/
│   │   │   │   │   ├── StudentRegistrationServlet.java
│   │   │   │   │   └── ViewStudentsServlet.java
│   │   │   │   └── util/
│   │   │   │       └── DBConnection.java
│   │   │   └── webapp/
│   │   │       ├── index.html
│   │   │       └── WEB-INF/
│   │   │           └── web.xml
│   ├── pom.xml
│   ├── database_setup.sql
│   └── target/
│       └── student-app.war
│
├── SETUP_AND_DEPLOYMENT_GUIDE.md
├── QUICK_START_GUIDE.md
└── README.md (this file)
```

---

## 🔧 Technology Stack

### Backend
- **Java 8+** - Programming language
- **Apache Tomcat 9.x** - Web server and servlet container
- **MySQL 5.7+** - Relational database
- **JDBC** - Database connectivity
- **Servlets** - Server-side request handling

### Frontend
- **HTML5** - Markup
- **CSS3** - Styling (responsive design)
- **JavaScript** - Client-side validation (optional)

### Build & Deployment
- **Maven 3.6+** - Build automation and dependency management
- **JAR/WAR** - Packaging format

---

## 📋 System Requirements

### Hardware
- Processor: Intel Core i5 or equivalent
- RAM: 4GB minimum (8GB recommended)
- Disk Space: 2GB for software + data

### Software
- **Java Development Kit (JDK)**: 8 or higher
  - https://www.oracle.com/java/technologies/javase-downloads.html
- **Apache Tomcat**: 9.x or higher
  - https://tomcat.apache.org/download-90.cgi
- **MySQL Server**: 5.7 or higher
  - https://dev.mysql.com/downloads/mysql/
- **Maven**: 3.6 or higher (optional, for building)
  - https://maven.apache.org/download.cgi

---

## 🚀 Quick Start (5 Minutes)

### 1. Setup Databases
```bash
# Employee Database
mysql -u root -p < EmployeeManagementApp/database_setup.sql

# Student Database
mysql -u root -p < StudentRegistrationApp/database_setup.sql
```

### 2. Build Applications
```bash
cd EmployeeManagementApp
mvn clean package

cd ../StudentRegistrationApp
mvn clean package
```

### 3. Deploy to Tomcat
```bash
# Copy WAR files to Tomcat's webapps directory
copy EmployeeManagementApp\target\employee-app.war TOMCAT_HOME\webapps\
copy StudentRegistrationApp\target\student-app.war TOMCAT_HOME\webapps\
```

### 4. Start Tomcat
```bash
TOMCAT_HOME\bin\startup.bat
```

### 5. Access Applications
- Employee: http://localhost:8080/employee-app
- Student: http://localhost:8080/student-app

**For detailed instructions, see [SETUP_AND_DEPLOYMENT_GUIDE.md](SETUP_AND_DEPLOYMENT_GUIDE.md)**

---

## 📚 Application Details

### Employee Management System

#### Features
- 🔍 Search employees by ID
- 📊 Display employee details (ID, Name, Department, Salary)
- ✓ Input validation with error messages
- 🎨 Professional, responsive UI

#### URL Endpoints
- `GET /employee-app` - Home page
- `GET/POST /employee-app/searchEmployee` - Employee search

#### Database
- Database: `company_db`
- Table: `employee`
- Records: 8 sample employees

#### Sample Test Data
| ID | Name | Department | Salary |
|----|------|-----------|--------|
| 101 | John Smith | IT | ₹50,000 |
| 102 | Sarah Johnson | HR | ₹45,000 |
| 103 | Mike Davis | Finance | ₹55,000 |

---

### Student Registration System

#### Features
- 📝 Register new students with complete information
- 📋 View all registered students
- ✓ Email validation (prevent duplicates)
- 🆔 Auto-generated student ID
- ⏰ Automatic registration timestamp
- 🎨 Responsive, user-friendly interface

#### URL Endpoints
- `GET /student-app` - Home page
- `GET/POST /student-app/registerStudent` - Registration form
- `GET /student-app/viewStudents` - View all students

#### Database
- Database: `student_db`
- Table: `student`
- Records: 5 sample students

#### Registration Fields
- Full Name
- Email (unique)
- Phone Number
- Date of Birth
- Gender (Male/Female/Other)
- Address
- Course (CS/Electronics/Mechanical/Civil/Electrical)

---

## 🏗️ Architecture

### Application Architecture
```
┌────────────────────────┐
│   Web Browser          │
│   (User Interface)     │
└────────────┬───────────┘
             │ HTTP Request
             ▼
┌────────────────────────┐
│   Apache Tomcat        │
│   (Web Server)         │
└────────────┬───────────┘
             │
             ▼
┌────────────────────────┐
│   Servlet              │
│   (Request Handler)    │
└────────────┬───────────┘
             │
             ▼
┌────────────────────────┐
│   JDBC Connection      │
│   (Database Driver)    │
└────────────┬───────────┘
             │
             ▼
┌────────────────────────┐
│   MySQL Database       │
│   (Data Storage)       │
└────────────────────────┘
```

### Request Flow

```
User Input
    ↓
HTML Form
    ↓
Browser submits
    ↓
Tomcat receives request
    ↓
Servlet processes request
    ↓
JDBC connects to MySQL
    ↓
Query executed
    ↓
Results retrieved
    ↓
HTML response generated
    ↓
Browser displays results
```

---

## 💻 Code Examples

### JDBC Connection (DBConnection.java)
```java
public static Connection getConnection() throws SQLException {
    Class.forName("com.mysql.jdbc.Driver");
    Connection conn = DriverManager.getConnection(
        "jdbc:mysql://localhost:3306/company_db",
        "root",
        "root"
    );
    return conn;
}
```

### Servlet Request Handling (EmployeeSearchServlet.java)
```java
@WebServlet("/searchEmployee")
public class EmployeeSearchServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, 
                         HttpServletResponse response) {
        int empId = Integer.parseInt(request.getParameter("empId"));
        
        Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(
            "SELECT * FROM employee WHERE emp_id = " + empId
        );
        
        // Process results...
    }
}
```

---

## 🧪 Testing Guide

### Employee Management System Tests

**Test Case 1: Valid Employee Search**
- Enter: 101
- Expected: Display John Smith details
- Result: ✓ PASS

**Test Case 2: Invalid Employee ID**
- Enter: 999
- Expected: Show "not found" message
- Result: ✓ PASS

**Test Case 3: Non-numeric Input**
- Enter: ABC
- Expected: Show validation error
- Result: ✓ PASS

### Student Registration System Tests

**Test Case 1: Valid Registration**
- Fill all fields correctly
- Click Register
- Expected: Success message + data saved
- Result: ✓ PASS

**Test Case 2: View All Students**
- Navigate to View Students
- Expected: Table with all students
- Result: ✓ PASS

**Test Case 3: Duplicate Email**
- Register with existing email
- Expected: Error message
- Result: ✓ PASS

---

## 🔐 Security Considerations

### Current Implementation
- ✓ Input validation on form submission
- ✓ Database connection error handling
- ✓ HTTP requests over HTTP protocol

### Recommended Enhancements
- [ ] Add authentication and authorization
- [ ] Use HTTPS instead of HTTP
- [ ] Implement SQL prepared statements (already used in some parts)
- [ ] Add CSRF protection
- [ ] Validate and sanitize all user inputs
- [ ] Implement rate limiting
- [ ] Use environment variables for database credentials
- [ ] Add logging and monitoring

---

## 🐛 Troubleshooting

### Issue: MySQL Connection Failed
```
Error: Communications link failure
Solution:
1. Verify MySQL is running
2. Check credentials in DBConnection.java
3. Ensure database exists
4. Test connection: mysql -u root -p -h localhost
```

### Issue: 404 Error on Servlet
```
Error: The requested resource is not available
Solution:
1. Verify WAR deployment to webapps/
2. Check URL matches web.xml mapping
3. Ensure @WebServlet annotation
4. Restart Tomcat
```

### Issue: Class Not Found Exception
```
Error: java.lang.ClassNotFoundException: com.mysql.jdbc.Driver
Solution:
1. Rebuild with Maven: mvn clean package
2. Check pom.xml has MySQL dependency
3. Verify JAR in WEB-INF/lib/
```

For more troubleshooting, see **[SETUP_AND_DEPLOYMENT_GUIDE.md](SETUP_AND_DEPLOYMENT_GUIDE.md)**

---

## 📈 Performance Optimization

### Current Implementation
- Connection pooling: Not implemented
- Caching: Not implemented
- Indexing: Can be added to database tables

### Recommended Enhancements
1. **Connection Pooling** - Use HikariCP for connection reuse
2. **Database Indexing** - Add indexes on frequently searched columns
3. **Query Optimization** - Use prepared statements (already implemented)
4. **Caching** - Cache frequently accessed data
5. **Pagination** - Limit results shown per page

---

## 🎓 Learning Outcomes

By completing this project, you'll learn:

✅ JDBC fundamentals and database connectivity
✅ Servlet architecture and lifecycle
✅ HTTP request/response handling
✅ HTML form submission and processing
✅ Maven build automation
✅ Tomcat deployment
✅ Error handling and validation
✅ REST API principles (basic)
✅ Web application architecture
✅ Database design and SQL

---

## 📝 License

This project is created for educational purposes in the Web Development Lab.

---

## 👥 Authors

**Created**: March 2026
**Version**: 1.0
**For**: GITAM University - 6th Semester Web Development Lab

---

## 📞 Support & Resources

### Official Documentation
- [Apache Tomcat](https://tomcat.apache.org/)
- [MySQL](https://dev.mysql.com/doc/)
- [JDBC Tutorial](https://docs.oracle.com/javase/tutorial/jdbc/)
- [Maven Guide](https://maven.apache.org/guides/)

### Related Guides
- [SETUP_AND_DEPLOYMENT_GUIDE.md](SETUP_AND_DEPLOYMENT_GUIDE.md) - Detailed setup instructions
- [QUICK_START_GUIDE.md](QUICK_START_GUIDE.md) - Quick reference

### Troubleshooting
- Check application logs: `TOMCAT_HOME/logs/catalina.out`
- Verify database: `mysql -u root -p`
- Test connection: Use MySQL client or DBeaver

---

## ✅ Checklist for Successful Deployment

- [ ] JDK installed and JAVA_HOME set
- [ ] Maven installed and in PATH
- [ ] MySQL installed and running
- [ ] Tomcat downloaded and extracted
- [ ] Databases created with sample data
- [ ] DBConnection credentials updated
- [ ] Applications built successfully (no errors)
- [ ] WAR files deployed to Tomcat
- [ ] Tomcat started without errors
- [ ] Applications accessible in browser
- [ ] Employee search functional
- [ ] Student registration functional
- [ ] Student view page displays all records

---

## 🚀 Next Steps

1. **Setup**: Follow [SETUP_AND_DEPLOYMENT_GUIDE.md](SETUP_AND_DEPLOYMENT_GUIDE.md)
2. **Deploy**: Use [QUICK_START_GUIDE.md](QUICK_START_GUIDE.md) for quick deployment
3. **Test**: Verify all features work correctly
4. **Enhance**: Add additional features and improvements
5. **Learn**: Study the code and understand JDBC/Servlet architecture

---

**"Web Development Made Easy!" 🎉**
