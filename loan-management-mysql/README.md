# Loan Management System (MySQL / XAMPP Edition)

JavaFX + JPA/Hibernate + MySQL (adapted for XAMPP / MySQL Workbench).

## Prerequisites
JDK 21, Eclipse or Apache NetBeans 22+, XAMPP (MySQL running on port 3306), Git

## Database Setup
Start **MySQL** in XAMPP Control Panel (port `3306`, user `root`, empty password).
Databases `loan_management` and `loan_management_test` are created automatically (`createDatabaseIfNotExist=true`) and tables are created/updated automatically by Hibernate (`hibernate.hbm2ddl.auto=update`), or you can run `db/schema.sql` and `db/sample-data.sql` in phpMyAdmin / MySQL Workbench.

## Run
`mvn clean javafx:run`
`mvn test`
