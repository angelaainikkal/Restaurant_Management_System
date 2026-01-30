🍽️ Spice Garden – Restaurant Management System

A Java Swing–based Restaurant Management System that simulates real-world restaurant operations with role-based access, interactive GUI, and complete workflow handling—from reservations to payments.

📌 Project Overview

Spice Garden is a desktop application developed using Java and Swing that manages restaurant operations efficiently. The system supports multiple user roles (Manager, Chef, Waiter, Receptionist) and integrates key restaurant functionalities such as menu management, inventory tracking, order processing, billing, payments, and reporting.

The application emphasizes object-oriented design, modular architecture, and real-world business logic.

👥 User Roles & Responsibilities
🔹 Manager

Manage menu (add, remove, view items)

Manage inventory and ingredients

View restaurant reports (orders, revenue, tables, employees)

Manage employees (Chef, Waiter, Manager)

Access order management

🔹 Chef

View all orders

View pending orders

Update order status (Confirmed → Preparing → Ready)

🔹 Waiter

Create and manage customer orders

View ready orders

Mark orders as delivered

Generate bills

Process payments (Cash, Card, UPI, Wallet)

View all bills

🔹 Receptionist

Handle reservations and walk-ins

Allocate tables optimally

Free tables

View reservation details

⚙️ Features
🍽️ Menu Management

Add, remove, search, and filter menu items

Toggle item availability

Categorization of dishes

📦 Inventory Management

Ingredient tracking with units and thresholds

Low-stock alerts

Restocking and deletion of ingredients

Input validation and error handling

🪑 Table & Reservation System

Supports reservations and walk-ins

Smart table allocation using best-fit combinations

Real-time table status tracking (Available / Occupied)

🧾 Order Management

Full order lifecycle:

PENDING → CONFIRMED → PREPARING → READY → DELIVERED / CANCELLED

Item-level order tracking

Subtotal, tax, discount, and total calculation

💳 Billing & Payment

Automated bill generation

Partial and full payments supported

Multiple payment methods

Refund and payment status tracking

👨‍💼 Employee Management

Add, remove, and view employees

Role-based employee actions

Unique employee IDs

📊 Reports & Analytics

Order statistics by status

Revenue calculation

Table availability summary

Employee role distribution

🖥️ User Interface

Built using Java Swing & AWT

Smooth navigation using CardLayout

Dynamic tables using JTable and DefaultTableModel

Input dialogs and validations using JOptionPane

Clean, modular panel-based UI design

🧠 Technologies & Concepts Used

Java

Java Swing & AWT

Object-Oriented Programming

Inheritance

Abstraction

Encapsulation

Polymorphism

Collections Framework

ArrayList, HashMap, Streams

Enums for state management

Exception Handling

MVC-style modular design

GUI event handling