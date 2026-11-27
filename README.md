# ⚡ Electricity Bill Calculator

## 📌 Project Overview
The Electricity Bill Calculator is a desktop-based GUI application developed using **Java Swing**. It calculates electricity bills based on the number of units consumed by a consumer.

The application provides a simple and user-friendly interface where users can enter consumer details, select a consumer category, enter electricity consumption, and calculate the estimated electricity bill.

## 🎯 Objectives
- To develop a user-friendly electricity billing application.
- To calculate electricity charges based on unit consumption.
- To understand Java GUI development using Swing.
- To implement event handling and conditional statements.
- To perform basic input validation and exception handling.

## 🛠️ Technologies Used
- **Programming Language:** Java
- **GUI Framework:** Java Swing
- **IDE:** Visual Studio Code
- **Layout Manager:** BorderLayout and GridLayout
- **Event Handling:** ActionListener

## ✨ Features
- Consumer name input.
- Consumer ID input.
- Electricity units consumption input.
- Consumer category selection:
  - Residential
  - Commercial
- Automatic electricity bill calculation.
- Slab-wise electricity tariff calculation.
- Additional 20% charge for commercial consumers.
- Bill summary display.
- Reset functionality.
- Input validation and error handling.

## 💰 Electricity Tariff Structure

The project uses the following illustrative electricity tariff:

| Units Consumed | Rate per Unit |
|---|---:|
| 0–100 Units | ₹3 |
| 101–200 Units | ₹5 |
| 201–300 Units | ₹7 |
| Above 300 Units | ₹8 |

**Note:** These are sample rates used for educational purposes and do not represent official electricity provider tariffs.

## 🧮 Calculation Logic

The electricity bill is calculated using slab-wise rates.

Example: If a consumer uses 250 units:

- First 100 units = 100 × ₹3 = ₹300
- Next 100 units = 100 × ₹5 = ₹500
- Remaining 50 units = 50 × ₹7 = ₹350

**Total Bill = ₹1,150**

For commercial consumers, an additional 20% charge is applied to the calculated bill.

## 📂 Project Structure

```text
ElectricityBillCalculator/
│
├── ElectricityBillCalculator.java
│
├── README.md
│
└── .gitignore
```

## ⚙️ Installation and Execution

### Prerequisites
- Java Development Kit (JDK 8 or above).
- Visual Studio Code or any Java-supported IDE.
- Java compiler (javac).

### Steps to Run

**Step 1:** Clone the repository.

```bash
git clone https://github.com/your-username/ElectricityBillCalculator.git
```

**Step 2:** Navigate to the project directory.

```bash
cd ElectricityBillCalculator
```

**Step 3:** Compile the Java program.

```bash
javac ElectricityBillCalculator.java
```

**Step 4:** Run the application.

```bash
java ElectricityBillCalculator
```

## 🖥️ Application Workflow

1. Launch the Electricity Bill Calculator application.
2. Enter the consumer name.
3. Enter the consumer ID.
4. Enter the number of electricity units consumed.
5. Select the consumer category.
6. Click the Calculate Bill button.
7. View the calculated electricity bill.
8. Click Reset to clear all input fields.

## 📚 Java Concepts Used
- Classes and Objects
- Inheritance
- Java Swing Components
- Event Handling
- ActionListener Interface
- Conditional Statements
- Exception Handling
- Arithmetic Operations
- Layout Managers

## 🚀 Future Enhancements
- Database connectivity using MySQL.
- Consumer registration and login.
- Monthly electricity bill history.
- PDF bill generation and printing.
- Graphical representation of electricity consumption.
- Integration with real electricity tariff data.
- Admin dashboard for consumer management.

## 👨‍💻 Author
**Name:** Atharva Bhardwaj  
**Department:** Information Technology  
**Project:** Electricity Bill Calculator  
**Language:** Java

## 📄 License
This project is developed for educational and academic purposes.
