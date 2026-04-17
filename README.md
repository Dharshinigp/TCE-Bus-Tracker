# TCE Bus Tracker

A comprehensive Android application designed to track and manage college buses efficiently for students, faculty, and administration at Thiagarajar College of Engineering.

## 🚀 Features

### For Students
*   **Real-time Tracking**: View the live location of college buses on a map.
*   **Bus Booking**: Book a seat on a specific bus route and stop.
*   **Dashboard**: View your last booking details (Bus ID, Route, and Stop).
*   **Schedules**: Access complete bus schedules and route information.
*   **Alerts**: Receive notifications for bus arrival.

### For Faculty
*   **Personalized Dashboard**: See details of the bus booked for the latest trip.
*   **Quick Tracking**: Track the specific bus you've booked with a single click from the dashboard.
*   **Booking Management**: Simple interface to choose routes and stops.

### For Admin
*   **Fleet Management**: Add and manage buses in the system.
*   **Route Management**: Create and update bus routes and stops.
*   **Driver Assignment**: Assign drivers to specific buses.
*   **Real-time Monitoring**: Monitor the status of all buses (On Time, Delayed, Breakdown).
*   **User Feedback**: View feedback submitted by students and faculty.

### For Drivers
*   **Location Sharing**: Start/Stop GPS tracking to share real-time location with users.
*   **Status Updates**: Update the bus status (e.g., Breakdown, Delayed) to inform users.

## 🛠 Tech Stack
*   **Language**: Java
*   **Database**: SQLite (Local storage)
*   **Map Integration**: OSMDroid (OpenStreetMap)
*   **UI Components**: Material Design, CardViews, Toolbars
*   **Background Services**: Android Foreground Services for live tracking

## 📂 Project Structure
*   `activities/`: Contains all screen controllers (Dashboards, Login, Signup, Tracking, etc.).
*   `services/`: Background service for continuous location tracking.
*   `models/`: Data classes for Bus, Route, Driver, etc.
*   `utils/`: Helper classes like `DatabaseHelper` for DB operations and `SmsUtils`.

## ⚙️ Setup Instructions
1.  **Clone the repository**.
2.  Open the project in **Android Studio**.
3.  Ensure you have the required SDK versions (Target SDK 34).
4.  Sync Gradle and run the app on an emulator or physical device.

## 📊 Database
The app uses an SQLite database (`TCEBusTracker.db`) with the following tables:
*   `users`: Stores user credentials and roles.
*   `buses`: Stores bus details and current status.
*   `routes`: Defines available bus routes.
*   `stops`: Stores coordinates and names of bus stops.
*   `bookings`: Tracks user seat reservations.
*   `drivers`: Stores driver contact information.

## 📝 Credentials for Demo
*   **Admin**: `admin@tce.edu` / `password123`
*   **Other Users**: Register via the Signup screen.

---
Developed for **Thiagarajar College of Engineering**
