# Banking Management System (Java Swing + MySQL via JDBC)

## Overview
Desktop banking management system in Java using Swing for GUI and MySQL for persistent storage via JDBC.

## Requirements
- Java JDK 8+
- MySQL server (create database and user as shown below)
- MySQL Connector/J (add mysql-connector-java-X.jar to classpath)
- Any Java IDE (IntelliJ, Eclipse) or command-line javac/java

## MySQL Setup
1. Start MySQL server.
2. Create database and user (example):

```sql
CREATE DATABASE bankdb;
CREATE USER 'bankuser'@'localhost' IDENTIFIED BY 'bankpass';
GRANT ALL PRIVILEGES ON bankdb.* TO 'bankuser'@'localhost';
FLUSH PRIVILEGES;
```
3. Run `schema.sql` to create tables:
```sql
USE bankdb;
-- then run the contents of schema.sql provided in this repo
```

## How to compile & run (command-line)
1. Place `mysql-connector-java-x.x.x.jar` in `lib/` folder.
2. Compile:
   ```bash
   javac -cp "lib/*" -d out $(find src -name "*.java")
   ```
3. Run:
   ```bash
   java -cp "out:lib/*" com.bank.Main
   ```

## Notes
- Update DB configuration in `src/com/bank/DB.java` (URL, USER, PASS) to match your MySQL credentials.
- Transactions table stores deposit/withdraw entries for audit.
