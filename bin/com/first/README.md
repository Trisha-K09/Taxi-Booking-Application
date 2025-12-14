# 🚖 Taxi Booking Application (Console Based)

## 📌 Project Overview
This is a **console-based Taxi Booking Application** developed using **Core Java** following **Object-Oriented Programming (OOPs)** principles.

The application simulates how taxis are allocated to customers based on:
- Taxi availability
- Minimum distance from pickup point
- Least total earnings (fair allocation)


## 🛠️ Technologies Used
- Java (Core Java)
- OOP Concepts
- Collections Framework
- Console I/O


## 🧩 OOP Concepts Implemented
- **Encapsulation** – Data hiding using private variables & getters
- **Abstraction** – Business logic separated into classes
- **Modularity** – Separate classes for Taxi, Booking, Customer, and System

---
##Let me explain how this application works
## 🚦 How the System Works
1. Customers request taxis with:
   - Pickup point
   - Drop point
   - Pickup time
2. System finds:
   - Free taxis
   - Nearest taxi
   - Taxi with least earnings (if tie)
3. Booking is assigned
4. Taxi details and earnings are updated
5. All bookings are displayed at the end

---

## 💰 Fare Calculation Logic
- Base Fare: ₹100
- First 5 km free
- ₹10 per km after 5 km
- Distance between points = |Pickup - Drop| × 15 km

---

## ▶️ How to Run
1. Clone the repository
   ```bash
   git clone https://github.com/your-username/Taxi-Booking-Application.git

