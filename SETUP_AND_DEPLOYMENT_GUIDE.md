# Complete Setup and Deployment Guide

## Overview
This guide provides step-by-step instructions for deploying both the Employee Management System and Student Registration System on Apache Tomcat Server using JDBC database connectivity.

---

## PROJECT STRUCTURE

### Employee Management App
```
EmployeeManagementApp/
├── src/main/java/com/employee/
│   ├── servlet/
│   │   └── EmployeeSearchServlet.java
│   └── util/
│       └── DBConnection.java
├── src/main/webapp/
│   ├── WEB-INF/
│   │   └── web.xml
│   └── index.html
├── database_setup.sql
└── pom.xml
```

### Student Registration App
```
StudentRegistrationApp/
├── src/main/java/com/student/
│   ├── servlet/
│   │   ├── StudentRegistrationServlet.java
│   │   └── ViewStudentsServlet.java
│   └── util/
│       └── DBConnection.java
├── src/main/webapp/
│   ├── WEB-INF/
│   │   └── web.xml
│   └── index.html
├── database_setup.sql
└── pom.xml
```

---

## PREREQUISITES

### Required Software
1. **Java Development Kit (JDK)**: Version 8 or higher
   - Download: https://www.oracle.com/java/technologies/javase-downloads.html
   - Set JAVA_HOME environment variable

2. **Apache Tomcat**: Version 9.x or higher
   - Download: https://tomcat.apache.org/download-90.cgi
   - Extract to a directory (e.g., C:\tomcat9 or /opt/tomcat9)

3. **MySQL Server**: Version 5.7 or higher
   - Download: https://dev.mysql.com/downloads/mysql/
   - Install and start MySQL service

4. **Maven**: Version 3.6.x or higher
   - Download: https://maven.apache.org/download.cgi
   - Add Maven to PATH environment variable

5. **MySQL JDBC Driver** (Connector/J)
   - Included in pom.xml dependencies
   - Version: 5.1.49

---

## STEP 1: DATABASE SETUP

### For Employee Management System

1. Open MySQL Command Prompt or MySQL Workbench
2. Execute the following command:
```bash
mysql -u root -p < EmployeeManagementApp/database_setup.sql
```

Or manually execute the SQL:
```sql
CREATE DATABASE IF NOT EXISTS company_db;
USE company_db;

CREATE TABLE employee (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    salary DECIMAL(10, 2) NOT NULL
);

INSERT INTO employee (emp_id, emp_name, department, salary) VALUES 
(101, 'John Smith', 'IT', 50000.00),
(102, 'Sarah Johnson', 'HR', 45000.00),
(103, 'Mike Davis', 'Finance', 55000.00),
(104, 'Lisa Wilson', 'Marketing', 48000.00),
(105, 'James Brown', 'IT', 52000.00),
(106, 'Emma White', 'Operations', 46000.00),
(107, 'Robert Taylor', 'Finance', 58000.00),
(108, 'Jennifer Lee', 'HR', 47000.00);
```

3. Verify data:
```sql
USE company_db;
SELECT * FROM employee;
```

### For Student Registration System

1. Execute the following command:
```bash
mysql -u root -p < StudentRegistrationApp/database_setup.sql
```

Or manually execute the SQL:
```sql
CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE student (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone_number VARCHAR(15) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender ENUM('Male', 'Female', 'Other') NOT NULL,
    address VARCHAR(255) NOT NULL,
    course VARCHAR(50) NOT NULL,
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO student (student_name, email, phone_number, date_of_birth, gender, address, course) VALUES 
('Rajesh Kumar', 'rajesh@email.com', '9876543210', '2004-05-15', 'Male', '123 Main St, Delhi', 'Computer Science'),
('Priya Singh', 'priya@email.com', '9876543211', '2004-06-20', 'Female', '456 Oak Ave, Mumbai', 'Electronics'),
('Amit Patel', 'amit@email.com', '9876543212', '2004-07-10', 'Male', '789 Pine Rd, Bangalore', 'Mechanical'),
('Anjali Verma', 'anjali@email.com', '9876543213', '2004-08-25', 'Female', '321 Elm St, Pune', 'Civil'),
('Vikram Singh', 'vikram@email.com', '9876543214', '2004-09-12', 'Male', '654 Maple Dr, Chennai', 'Computer Science');
```

2. Verify data:
```sql
USE student_db;
SELECT * FROM student;
```

---

## STEP 2: CONFIGURE DATABASE CREDENTIALS

### Update DBConnection.java files

Both applications have DBConnection.java files. Update the following if your credentials are different:

**Employee Management App**: `EmployeeManagementApp/src/main/java/com/employee/util/DBConnection.java`

```java
private static final String DRIVER = "com.mysql.jdbc.Driver";
private static final String URL = "jdbc:mysql://localhost:3306/company_db";
private static final String USER = "root";      // Change if different
private static final String PASSWORD = "root";  // Change if different
```

**Student Registration App**: `StudentRegistrationApp/src/main/java/com/student/util/DBConnection.java`

```java
private static final String DRIVER = "com.mysql.jdbc.Driver";
private static final String URL = "jdbc:mysql://localhost:3306/student_db";
private static final String USER = "root";      // Change if different
private static final String PASSWORD = "root";  // Change if different
```

---

## STEP 3: BUILD APPLICATIONS WITH MAVEN

### For Employee Management System

Open Command Prompt/Terminal and navigate to the project directory:

```bash
cd EmployeeManagementApp
mvn clean package
```

This will generate `employee-app.war` in the `target/` directory.

### For Student Registration System

```bash
cd StudentRegistrationApp
mvn clean package
```

This will generate `student-app.war` in the `target/` directory.

**Troubleshooting:**
- If Maven is not recognized, add it to PATH or use full path to `mvn.cmd`
- Ensure JDK is installed and JAVA_HOME is set correctly
- Use `-DskipTests` flag to skip test execution: `mvn clean package -DskipTests`

---

## STEP 4: DEPLOY ON TOMCAT SERVER

### Method 1: Copy WAR Files to webapps

1. Locate Tomcat installation directory
2. Navigate to `TOMCAT_HOME/webapps/` directory
3. Copy the generated WAR files:
   - Copy `EmployeeManagementApp/target/employee-app.war` to `webapps/`
   - Copy `StudentRegistrationApp/target/student-app.war` to `webapps/`

4. Start Tomcat server:
   - **Windows**: Run `TOMCAT_HOME/bin/startup.bat`
   - **Linux/Mac**: Run `TOMCAT_HOME/bin/startup.sh`

5. Tomcat will automatically extract and deploy the WAR files

### Method 2: Using Tomcat Manager (if enabled)

1. Start Tomcat
2. Access Tomcat Manager at: `http://localhost:8080/manager/html`
3. Login with Tomcat credentials (default: admin/admin)
4. Upload WAR files using "Select WAR file to upload" option
5. Click Deploy

### Method 3: Manual Extraction

1. Extract WAR files manually:
```bash
jar xf employee-app.war -C TOMCAT_HOME/webapps/employee-app/
jar xf student-app.war -C TOMCAT_HOME/webapps/student-app/
```

2. Restart Tomcat

---

## STEP 5: VERIFY DEPLOYMENT

### Start Tomcat

**Windows:**
```bash
cd TOMCAT_HOME\bin
startup.bat
```

**Linux/Mac:**
```bash
cd TOMCAT_HOME/bin
./startup.sh
```

### Check Tomcat Logs

```bash
# Windows
TOMCAT_HOME\logs\catalina.out

# Linux/Mac
TOMCAT_HOME/logs/catalina.out
```

### Access Applications

1. **Employee Management System**:
   - URL: `http://localhost:8080/employee-app`
   - Home: `http://localhost:8080/employee-app/index.html`
   - Search: `http://localhost:8080/employee-app/searchEmployee`

2. **Student Registration System**:
   - URL: `http://localhost:8080/student-app`
   - Home: `http://localhost:8080/student-app/index.html`
   - Register: `http://localhost:8080/student-app/registerStudent`
   - View Students: `http://localhost:8080/student-app/viewStudents`

---

## STEP 6: TESTING

### Employee Management System Testing

1. Navigate to: `http://localhost:8080/employee-app/searchEmployee`
2. Click "Search Employee" button
3. Enter an Employee ID (101-108)
4. Click "Search"
5. Verify that employee details are displayed correctly

**Test Cases:**
- Valid ID (e.g., 101): Should display employee details
- Invalid ID (e.g., 999): Should show "Employee not found"
- Empty ID: Should show validation error
- Non-numeric ID: Should show error message

### Student Registration System Testing

1. **Register Student**:
   - Navigate to: `http://localhost:8080/student-app/registerStudent`
   - Fill in all required fields
   - Click "Register"
   - Verify success message

2. **View All Students**:
   - Navigate to: `http://localhost:8080/student-app/viewStudents`
   - Verify that newly registered students appear in the list
   - Check that all student records are displayed correctly

**Test Cases:**
- Register with valid data: Should successfully save to database
- Register with duplicate email: Should show error
- Register with missing fields: Should show validation error
- View students: Should display all records in table format

---

## TROUBLESHOOTING

### MySQL Connection Issues

**Problem**: "Communications link failure"
```
Solution:
1. Verify MySQL is running: net start MySQL80 (Windows) or similar
2. Check database credentials in DBConnection.java
3. Verify database exists: SHOW DATABASES;
4. Test connection using MySQL client
```

### Servlet Not Found (404 Error)

**Problem**: Error 404 when accessing servlet
```
Solution:
1. Verify WAR file was deployed successfully
2. Check URL pattern matches web.xml configuration
3. Ensure @WebServlet annotation is correct
4. Check Tomcat logs for deployment errors
5. Restart Tomcat
```

### JDBC Driver Not Found

**Problem**: ClassNotFoundException for com.mysql.jdbc.Driver
```
Solution:
1. Verify mysql-connector-java is in pom.xml
2. Run: mvn clean package
3. Check that WAR file contains mysql-connector JAR in WEB-INF/lib/
4. Restart Tomcat
```

### Port Already in Use

**Problem**: Tomcat fails to start on port 8080
```
Solution:
1. Change Tomcat port in TOMCAT_HOME/conf/server.xml
2. Or kill process using port 8080:
   - Windows: netstat -ano | findstr :8080
   - Linux: lsof -i :8080
```

### Class Compilation Errors

**Problem**: Maven build fails with compilation errors
```
Solution:
1. Ensure JDK 8 or higher is installed
2. Set JAVA_HOME environment variable
3. Run: mvn clean (to remove old build files)
4. Run: mvn compile (to check compilation)
```

---

## ADDITIONAL FEATURES

### Employee Management System

- **Search by Employee ID**: Retrieve and display employee details
- **Formatted Display**: Professional table layout with salary formatting
- **Error Handling**: Validation for invalid inputs
- **Database Connection Pooling**: Can be extended for better performance

### Student Registration System

- **Student Registration**: Complete registration form with validation
- **View All Students**: Display all registered students in tabular format
- **Email Validation**: Prevent duplicate email entries
- **Auto-generated Fields**: Student ID and Registration timestamp
- **Course Selection**: Predefined course options

---

## FUTURE ENHANCEMENTS

1. **Employee Management**:
   - Add/Edit/Delete Employee functionality
   - Department-wise employee listing
   - Salary range search
   - Employee management dashboard

2. **Student Registration**:
   - Student login functionality
   - Update student information
   - Delete student records
   - Advanced search and filtering
   - Export to PDF/Excel

3. **General Improvements**:
   - Implement Connection Pooling (HikariCP)
   - Add Logging (Log4j)
   - Authentication and Authorization
   - Input Validation Framework
   - Database Transaction Management

---

## REFERENCES

- Apache Tomcat Documentation: https://tomcat.apache.org/
- MySQL Documentation: https://dev.mysql.com/doc/
- JDBC Tutorial: https://docs.oracle.com/javase/tutorial/jdbc/
- Servlet Documentation: https://javaee.github.io/servlet-spec/
- Maven Guide: https://maven.apache.org/guides/

---

## SUPPORT

For issues or questions:
1. Check Tomcat logs in TOMCAT_HOME/logs/
2. Verify MySQL is running and databases are created
3. Check database credentials in DBConnection.java
4. Ensure all JAR files are in WEB-INF/lib/ directory
5. Restart Tomcat server after making changes

---

**Created**: March 2026
**Version**: 1.0
**Author**: Web Development Lab
