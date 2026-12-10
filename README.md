# RiskGuard - AI Fraud Detection

A Java Spring Boot application with Python Flask AI service that monitors banking transactions in real-time, detects fraud using Gemini AI, assigns risk scores, and shows live alerts on a web dashboard.

Features

* Monitor banking transactions in real-time
* Detect fraud using Gemini AI
* Calculate risk score (0-100) for every transaction
* Flag high-risk transactions automatically
* Show live dashboard with charts and alerts
* Store all transactions and fraud cases in MySQL database
* Provide REST API endpoints for transaction processing and fraud checking

Technologies Used

* Java
* Spring Boot
* Maven
* Python
* Flask
* MySQL
* Google Gemini AI
* HTML, CSS, JavaScript

##Project DEMO

https://github.com/user-attachments/assets/demo.mov

https://github.com/user-attachments/assets/02d306d0-b887-4bce-8a08-c6bd6960e603

How It Works

1. User makes a banking transaction.
2. Transaction is sent to Spring Boot backend.
3. Backend sends transaction details to Python AI service.
4. Gemini AI analyzes the transaction for fraud patterns.
5. AI returns a risk score from 0 to 100.
6. If score is high, transaction is flagged as fraud.
7. Dashboard shows the result live with alert.

Tech Stack

* Java - Backend logic
* Spring Boot - REST API
* Python - AI service
* Flask - Python web server
* MySQL - Database
* Google Gemini AI - Fraud detection
* HTML, CSS, JavaScript - Dashboard

Project Status

Beginner-friendly fraud detection prototype under development.

Note

This project uses Gemini AI for fraud detection and rule-based checks.
Results depend on the transaction data and AI model response.



