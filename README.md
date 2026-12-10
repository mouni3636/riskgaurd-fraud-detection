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



https://github.com/user-attachments/assets/e72732f8-d724-4e4f-b4c3-e3ecf4de527b





How It Works

1. Customer Places an Order
    The customer enters the product details, name, email, location, order amount, payment method, and coupon information.
2. Order Details Are Submitted
    The Java Spring Boot backend receives the checkout request and processes the order details.
3. Risk Assessment
    The backend sends the relevant transaction details to the Python Flask risk assessment service for analysis.
4. Risk Analysis
    The risk engine evaluates factors such as order amount, new customers, unfamiliar devices, location, payment method, and suspicious coupon usage. AI-based analysis and risk rules help identify potentially fraudulent patterns.
5. Risk Score Calculation
    The system calculates a risk score from 0 to 100 based on the configured risk assessment logic.
6. Decision Making
    Based on the risk score and configured rules, the system assigns one of three decisions:
    * ALLOW: The order is considered low risk.
    * REVIEW: The order requires further verification.
    * BLOCK: The order is identified as high risk and is blocked by the system.
7. Dashboard Updates
    The dashboard displays order statistics, risk scores, decisions, and transaction details so users can monitor the results.
8. Data Storage
    MySQL stores transaction records and related risk assessment results for future reference.

System Architecture

Customer → Frontend Dashboard → Java Spring Boot Backend → Python Flask Risk Engine → Risk Assessment Result → Dashboard

MySQL is used to store transaction information and assessment results.

Project Objective

RiskGuard aims to help e-commerce platforms identify potentially fraudulent orders before checkout is completed, reduce financial risks, and support safer online transactions.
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



