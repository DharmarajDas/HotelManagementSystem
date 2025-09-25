# HotelManagementSystem

[![Java](https://img.shields.io/badge/Language-Java-blue)](https://www.java.com/)
[![License](https://img.shields.io/badge/License-MIT-green)](LICENSE)

## Project Overview
**HotelManagementSystem-Java** is a **console-based Hotel Management System** developed in Java.  
It allows users to manage hotel room bookings in real-time with features like check-in, check-out, guest management, room types, pricing, and admin operations.  
The system stores booking data in a simple text file, ensuring that room bookings persist even after program restart.

---

## Features
- **Room Management:**
  - Multiple room types: Standard, Deluxe, Suite, Family Room
  - Room pricing per type
  - Real-time availability check
- **Check-In / Check-Out:**
  - Guests can check-in to available rooms
  - Automatic calculation of check-out time based on stay duration
  - Bill generation (Room price × Days)
- **Guest Details:**
  - Stores guest name, mobile number, ID proof, and stay duration
  - Mobile number validated as 10-digit
  - ID proof validated (Aadhar, PAN, Passport, etc.)
- **Admin Features:**
  - Password-protected admin mode
  - View all guests with full details
  - Search by room number
  - Reset all rooms
- **Occupancy Table:**
  - Clean, single-line display for each room
  - Shows guest name, contact, ID, check-in, check-out, and days
- **Data Persistence:**
  - Room and guest data stored in `hotel_data.txt` in real-time

---

## Tech Stack
- **Language:** Java
- **Libraries:** Java Standard Library (java.util, java.time, java.io)
- **IDE:** Any Java IDE (Eclipse, IntelliJ, VS Code with Java extensions)
- **File Storage:** Simple text file for persistence (`hotel_data.txt`)

---

## Project Structure
HotelManagementSystem/
├── README.md
├── hotel_data.txt (auto-generated on first run)
└── src/
├── Main.java
├── Hotel.java
├── Room.java
├── Guest.java
├── FileManager.java
└── Util.java


---

## How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/DharmarajDas/HotelManagementSystem-Java.git
2. Open the project in your preferred Java IDE.

3. Navigate to the src folder.

4. Compile and run Main.java.

5. Follow on-screen prompts for check-in, check-out, and admin operations.

---

## Future Improvements

Add GUI using JavaFX or Swing for better user experience

Support multiple hotel branches

Add room service or extra charges

Connect to a database (MySQL, SQLite) instead of text file for scalability

Generate PDF receipts for guests

Add reporting for admin (daily/monthly occupancy, revenue)




