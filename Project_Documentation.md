# Expense Tracker App - Technical Documentation

## 1. Project Overview
This is a native Android application designed to track personal expenses. It allows users to add, edit, delete, and visualize their daily spending.

## 2. Technology Stack

### **Language: Java**
*   **Why used?** Java is the traditional and robust language for Android development. It provides strong type safety and a vast ecosystem of libraries.

### **Database: SQLite**
*   **Why used?** SQLite is an embedded database engine. It is serverless, requires no configuration, and stores data locally on the user's device. This ensures the app works offline and is very fast.

## 3. Key Components & Architecture

### **RecyclerView (`ExpenseAdapter`)**
*   **What is it?** A flexible view for providing a limited window into a large data set.
*   **Why used?** Unlike a standard ListView, RecyclerView "recycles" the views that scroll off-screen, making the app extremely memory efficient and smooth, even with hundreds of expense items.

### **Material Design Components**
*   **Components:** `MaterialCardView`, `FloatingActionButton`.
*   **Why used?** To adhere to modern Android design guidelines. Cards provide a clean, elevated look for individual expenses, and the FAB provides a prominent primary action button.

### **Custom Pie Chart (`PieChartView`)**
*   **What is it?** A custom class extending `View` that draws a chart using Android's `Canvas` API.
*   **Why used?** Instead of importing a large, heavy third-party library for a single chart, we implemented a lightweight custom view. This keeps the app size small and gives us full control over the design (colors, animations, etc.).

### **SimpleDateFormat**
*   **Why used?** To ensure consistent date formatting (`dd/MM/yyyy`) across the app, preventing errors when filtering expenses by month.

## 4. Data Flow
1.  **User Input:** User enters data in `AddExpenseActivity`.
2.  **Processing:** Data is validated and sent to `DatabaseHelper`.
3.  **Storage:** `DatabaseHelper` executes SQL queries (`INSERT`, `UPDATE`, `DELETE`) to modify the SQLite database.
4.  **Display:** `MainActivity` queries the database, filters data by the selected month, and passes it to the `ExpenseAdapter` to render on screen.
