
# Hotel Room Management System

A Java Swing desktop application for managing hotel room bookings, staff login, guest booking, viewing bookings, and canceling bookings.

This project is set up to run in **IntelliJ IDEA** with **Java 8** and **MySQL**.  
For beginners, the easiest database option is **XAMPP**, because it gives both MySQL and phpMyAdmin in one installation.

---

## Project Overview

This project includes:

- Staff login
- Guest options
- Room booking
- Booking cancellation
- Viewing current bookings
- Room availability display
- MySQL database integration

---

## Tech Stack

- Java Swing
- Java 8
- JDBC
- MySQL
- IntelliJ IDEA

---

## Important Notes Before You Start

Please follow these points carefully:

1. Use **Java 8**.
2. Open the project in **IntelliJ IDEA**.
3. Add the library files from the `lib` folder manually in IntelliJ.
4. Import the database from the `db/hrms_db.sql` file.
5. Run the project using `starthrms.java`.

This project was tested with **JDK 1.8** in IntelliJ.  
In the screenshots, the selected SDK is **1.8 / Oracle OpenJDK 1.8.0_202**.  
So for best compatibility, use **JDK 8**.

---

## Download Links

### 1) JDK 8
Use Java 8 only.

- JDK 8 download page: https://adoptium.net/temurin/releases/?version=8

If you already have Java 8 installed, that is fine.  
If IntelliJ shows Java 8 in Project Structure, you can continue.

---

### 2) IntelliJ IDEA Community Edition
Use IntelliJ IDEA Community Edition.

- Download IntelliJ IDEA: https://www.jetbrains.com/idea/download/
- IntelliJ getting started guide: https://www.jetbrains.com/help/idea/getting-started.html

---

### 3) XAMPP
This README uses XAMPP because it is easier for beginners.

- Download XAMPP: https://www.apachefriends.org/download.html

XAMPP includes:
- MySQL
- phpMyAdmin
- Apache

For this project, you mainly need **MySQL** and **phpMyAdmin**.

---

## Project Structure

Your project should look like this:

```text
Hotel Room MS/
├── .idea/
├── db/
│   └── hrms_db.sql
├── lib/
│   ├── jcalendar-1.4.jar
│   ├── mysql-connector-java-8.0.27.jar
│   └── rs2xml.jar
├── out/
├── src/
│   ├── HRMS_GUI/
│   │   ├── avlRoom.java
│   │   ├── cancleBook.java
│   │   ├── conn.java
│   │   ├── dashboard.java
│   │   ├── detailsAdd.java
│   │   ├── guestDash.java
│   │   ├── homePage.java
│   │   ├── infoin.java
│   │   ├── loginStaffPage.java
│   │   ├── showBook.java
│   │   ├── showbookGuest.java
│   │   └── starthrms.java
│   ├── HRMS_IMAGE/
│   └── META-INF/
├── .gitignore
└── Hotel Room MS.iml
```

---

## Required Library Files

The project uses these JAR files from the `lib` folder:

- `jcalendar-1.4.jar`
- `mysql-connector-java-8.0.27.jar`
- `rs2xml.jar`

### What these libraries do

- **jcalendar-1.4.jar** → used for date chooser/calendar
- **mysql-connector-java-8.0.27.jar** → used to connect Java with MySQL
- **rs2xml.jar** → used to show database table data inside JTable

Do not delete these files.

---

## Step-by-Step Setup Guide

## Step 1: Install Java 8

1. Open the JDK 8 link:
   - https://adoptium.net/temurin/releases/?version=8

2. Download and install Java 8.

3. After installation, open IntelliJ IDEA later and make sure the project uses **JDK 1.8**.

---

## Step 2: Install IntelliJ IDEA

1. Open:
   - https://www.jetbrains.com/idea/download/

2. Download **IntelliJ IDEA Community Edition**.

3. Install it normally.

4. Open IntelliJ after installation.

---

## Step 3: Install XAMPP

1. Open:
   - https://www.apachefriends.org/download.html

2. Download and install XAMPP.

3. Open **XAMPP Control Panel**.

4. Start:
   - **Apache**
   - **MySQL**

5. Make sure MySQL is running before using the app.

---

## Step 4: Import the Database

This project already contains the SQL file:

```text
db/hrms_db.sql
```

You must import this file into MySQL.

### Import using phpMyAdmin

1. Make sure **Apache** and **MySQL** are running in XAMPP.

2. Open your browser and go to:

```text
http://localhost/phpmyadmin
```

3. Click **New** in the left sidebar.

4. Create a new database named:

```text
hrms_db
```

5. After creating `hrms_db`, click on it.

6. Click the **Import** tab.

7. Click **Choose File**.

8. Select:

```text
db/hrms_db.sql
```

9. Click **Go**.

10. Wait for the import to finish.

Now the project database is ready.

---

## Step 5: Open the Project in IntelliJ

1. Open IntelliJ IDEA.

2. Click:

```text
File → Open
```

3. Select the main project folder:

```text
Hotel Room MS
```

4. Let IntelliJ load the project completely.

---

## Step 6: Set the Correct JDK in IntelliJ

This step is very important.

1. In IntelliJ, open:

```text
File → Project Structure
```

Shortcut:

```text
Ctrl + Alt + Shift + S
```

2. Click **Project** from the left side.

3. In **SDK**, select **JDK 1.8**.

4. In **Language level**, keep it compatible with Java 8.

5. Click **Apply** and then **OK**.

### Important
The screenshots for this project show **JDK 1.8 / Oracle OpenJDK 1.8.0_202**.  
So keep the project on **Java 8**.

---

## Step 7: Add the Libraries in IntelliJ

This is the step many people miss.

Even if the `lib` folder is present, you may still need to add the libraries manually in IntelliJ.

### Do this carefully:

1. Open:

```text
File → Project Structure
```

2. Click **Libraries** from the left panel.

3. If the libraries are already visible there, verify that these 3 are present:

- `jcalendar-1.4`
- `mysql-connector-java`
- `rs2xml`

4. If they are not already added, then click the **+** button.

5. Choose **Java**.

6. Open the `lib` folder.

7. Add these files one by one or all together:
   - `jcalendar-1.4.jar`
   - `mysql-connector-java-8.0.27.jar`
   - `rs2xml.jar`

8. Click **Apply**.

9. Click **OK**.

### Summary
Your IntelliJ project must use:

- **JDK 1.8**
- **3 JAR files from the `lib` folder**

Without this, the project may show errors such as:
- `DbUtils cannot be resolved`
- calendar/date chooser errors
- MySQL connection class errors

---

## Step 8: Run the Project

1. Open this file:

```text
src/HRMS_GUI/starthrms.java
```

2. Right-click `starthrms.java`.

3. Click:

```text
Run 'starthrms.main()'
```

Or click the green run button in IntelliJ.

This is the main starting file of the project.

---

## What You Should See

After running successfully, the project should open the main application window.

You should be able to access screens such as:

- Home page
- Staff login
- Dashboard
- Booking page
- Booking success message
- Booking list
- Cancel booking page

---

## Example Flow

A basic working flow is:

1. Open the app
2. Go to staff login
3. Enter the credentials stored in the database
4. Open dashboard
5. Make a booking
6. View bookings
7. Cancel a booking if needed

In the demo screenshots, an example login is shown using:

```text
Username: admin
Password: admin
```

If that does not work on your side, check the values stored in the `login` table inside the database.

---

## Common Problems and Fixes

## Problem 1: Project opens but shows library errors
### Example
- `DbUtils cannot be resolved`
- calendar component not found
- MySQL package not found

### Fix
Go to:

```text
File → Project Structure → Libraries
```

Then add:

- `jcalendar-1.4.jar`
- `mysql-connector-java-8.0.27.jar`
- `rs2xml.jar`

---

## Problem 2: The app runs but database features do not work
### Possible reason
MySQL is not running or database is not imported.

### Fix
1. Open XAMPP
2. Start **MySQL**
3. Open phpMyAdmin
4. Check whether the database `hrms_db` exists
5. If not, import `db/hrms_db.sql`

---

## Problem 3: Java version problem
### Fix
Use **Java 8 / JDK 1.8** only.

In IntelliJ:

```text
File → Project Structure → Project → SDK → JDK 1.8
```

---

## Problem 4: App starts but login does not work
### Fix
Check whether the `login` table contains valid records.

You can check this in phpMyAdmin by opening the `hrms_db` database and then opening the `login` table.

---

## Problem 5: Project works in IntelliJ but not in some other editor
### Fix
Use IntelliJ IDEA for this project.

This project has already been tested successfully in IntelliJ with manual library setup.

---

## How to Check That Everything Is Working

You can confirm setup is correct if:

- IntelliJ opens the project without red errors
- `starthrms.java` runs
- The home screen opens
- Login page opens
- Booking form opens
- Data is saved in database
- View booking screen shows records
- Cancel booking updates the records

---

## Recommended Way to Use This Project

For the easiest experience, use this exact combination:

- **IntelliJ IDEA**
- **Java 8**
- **XAMPP**
- **Database imported from `db/hrms_db.sql`**
- **Libraries manually added from `lib` folder**

This is the simplest and most beginner-friendly setup for this project.

---

## Screens You May See in the App

Depending on what you click, the app includes screens like:

- Main home page
- Staff login page
- Guest login/options page
- Dashboard with room summary
- Booking form
- Success message after booking
- Table of all bookings
- Cancel room booking screen
- Available room list

---

## Files You Should Not Remove

Do not remove these important parts:

- `db/hrms_db.sql`
- `lib/jcalendar-1.4.jar`
- `lib/mysql-connector-java-8.0.27.jar`
- `lib/rs2xml.jar`
- `src/HRMS_GUI/`
- `src/HRMS_IMAGE/`

---

## Quick Setup Summary

If you want the short version, do this:

1. Install Java 8
2. Install IntelliJ IDEA
3. Install XAMPP
4. Start Apache and MySQL in XAMPP
5. Create database `hrms_db`
6. Import `db/hrms_db.sql`
7. Open project in IntelliJ
8. Set SDK to Java 8
9. Add all JARs from `lib` in Project Structure → Libraries
10. Run `src/HRMS_GUI/starthrms.java`

---


## Final Note

This project is best opened in **IntelliJ IDEA**.  
If you follow the steps in this README exactly, a non-technical user should also be able to set it up and run it successfully.



## Application Screenshots

Here are the key screens of the **Hotel Room Management System** — a complete Java Swing desktop application with MySQL backend.

![alt text](showcase_images/landing_page.png)


### 1. Login Page

![alt text](showcase_images/LoginPage3.png) 
![alt text](showcase_images/LoginPage2.png) 
![alt text](showcase_images/LoginPage.png)

**Modern staff login interface** with fingerprint globe background, username and password fields.  
Designed with a professional dark theme and glowing cyan accents for better user experience.  
Supports secure authentication before accessing the management dashboard.

### 2. Main Dashboard / Home Menu
![alt text](showcase_images/Dashboard.png)

**Central navigation hub** of the application.  
Shows quick stats: Empty Rooms, Booked Rooms, Waiting List, and Staff Availability.  
Options include Make Booking, Cancel Booking, View Bookings, and Exit.

### 3. Booking Form

![alt text](showcase_images/BookingForm.png)
**Customer booking entry screen** with gradient purple theme.  
Fields include Name, Contact, Room No (dropdown), Government ID, Booking Date, Mail, and Duration.  
User-friendly layout with calendar picker and Back/Submit buttons.

### 4. Booking Success Confirmation

![alt text](showcase_images/BookingMsg.png)
**Success popup** shown after a booking is completed.  
Displays clear message like "Booking Successfull for Room FAMILY 103".  
Simple info dialog with OK button to return to the main flow.

### 5. View All Bookings / Room Status Table
![alt text](showcase_images/CancelBooking.png)

**Detailed bookings overview** in a colorful table format.  
Columns: RoomNo, Name, IDNo, Contact, Mail, RoomType.  
Cyan rows + magenta headers for high readability; shows both occupied and available rooms.

### 6. Cancel Booking Screen
![alt text](showcase_images/CancelBooking.png)

**Cancellation interface** where staff can select a room to cancel.  
Displays current bookings table + input field "Choose Room No".  
Includes Back and Cancel buttons for easy operation.

### 7. Cancellation Success Message
![alt text](showcase_images/CancelBooking2.png)

**Cancellation confirmation popup**.  
Shows simple "CANCELED" message with info icon after successful cancellation.  
Quick feedback to the user with OK button to close.

