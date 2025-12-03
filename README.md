# Expense Tracker 💰

A smart and simple Android application to track your daily income and expenses. This app helps you manage your personal finances by providing a clear overview of your spending habits through visual charts and detailed history.

## 📱 Features

*   **Track Transactions**: Easily log both **Income** and **Expenses**.
*   **Categorization**: Organize records with categories like Food, Travel, Rent, Salary, etc.
*   **Visual Analytics**: View a dynamic **Pie Chart** to analyze your spending distribution at a glance.
*   **Transaction History**: Scroll through a comprehensive list of all past transactions.
*   **Edit & Delete**: Full control to update or remove incorrect entries.
*   **Monthly Overview**: Track your total balance and spending for the current month.
*   **Offline Support**: All data is stored locally on your device.

## 📸 Screenshots

<!-- Upload your screenshots to a 'screenshots' folder or an image hosting site and link them here -->

| Home Screen | Add Expense | History |
|:-----------:|:-----------:|:-------:|
| <img src="screenshots/home.png" width="200" alt="Home Screen" /> | <img src="screenshots/add.png" width="200" alt="Add Expense" /> | <img src="screenshots/history.png" width="200" alt="History" /> |

## 🛠️ Tech Stack

*   **Language**: Java
*   **UI**: XML, Material Design Components
*   **Database**: SQLite (Local Storage)
*   **IDE**: Android Studio
*   **Architecture**: MVC (Model-View-Controller) pattern
*   **Custom Views**: Custom implementation for Pie Chart visualization

## 🚀 Getting Started

Follow these steps to run the project locally:

1.  **Clone the repository**:
    ```bash
    git clone https://github.com/your-username/ExpenseTracker.git
    ```
2.  **Open in Android Studio**:
    *   Launch Android Studio.
    *   Select **Open** and navigate to the cloned directory.
3.  **Build and Run**:
    *   Wait for Gradle sync to complete.
    *   Connect an Android device or start an Emulator.
    *   Click the **Run** (▶️) button.

## 📂 Project Structure

*   `MainActivity.java`: Handles the main dashboard and summary.
*   `AddExpenseActivity.java`: Screen to input new transactions.
*   `PieChartView.java`: Custom view class for drawing the spending chart.
*   `DatabaseHelper.java`: Manages SQLite database operations.

## 🤝 Contributing

Contributions are welcome! If you have suggestions for improvements or new features, feel free to open an issue or submit a pull request.

## 📄 License

This project is open-source and available for personal and educational use.
