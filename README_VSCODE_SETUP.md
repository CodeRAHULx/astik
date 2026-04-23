# College DBMS Project Setup (VS Code + MySQL + Java 8)

## 1) Required software

- JDK 8 (you already have this)
- MySQL Server 8.x (or compatible)
- VS Code extension: Extension Pack for Java

## 2) Required dependency (important for Java 8)

You can use MySQL Connector/J 9.x with Java 8.
Connector/J 9.7 supports JRE 8 or higher (official MySQL compatibility docs).

- Download: mysql-connector-j-9.7.0.jar (or keep your existing 9.x jar)
- Create folder: `lib`
- Put the jar inside: `lib/mysql-connector-j-9.7.0.jar`

The VS Code project is configured to auto-include jars from `lib/**/*.jar`.

## 3) Create database in MySQL

Run in MySQL:

```sql
CREATE DATABASE IF NOT EXISTS CollegeDB;
```

Your schema script already creates tables and sample data. The app is now aligned to:
`department, student, faculty, course, enrollment, teaches, exam, result, attendance, fees`.

## 4) Configure DB connection

Connection values are read from environment variables (or launch.json env):

- DB_URL
- DB_USER
- DB_PASSWORD

Default URL used by code:
`jdbc:mysql://localhost:3306/CollegeDB?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`

## 5) Run in VS Code

1. Open this folder in VS Code.
2. Install the Java extension pack if not already installed.
3. Open Run and Debug.
4. Select: `Run College Database App`
5. Click Run.

## 6) App flow in GUI

- Add Student
- Add Faculty
- Add Course
- Add Result
- View Students/Departments/Faculty/Courses/Enrollment/Teaches/Exams/Results/Attendance/Fees
- Student Performance (JOIN)

## 7) Common issues

- `No suitable driver`: mysql connector jar is missing from `lib`.
- `Access denied for user`: check DB_USER and DB_PASSWORD.
- `Unknown database 'CollegeDB'`: create database first.
- If connection fails with TLS errors on older Java 8 builds, update Java 8 to a recent update level (for example 8u261+).
