# Expense Tracker App - Feature Implementation Documentation

This document details the technical implementation of various Android features used in the Expense Tracker application. It explains **where** each feature is used in the code and **why** it is essential for the app's functionality.

## 1. Intents
*   **Where Used**: `MainActivity.java`, `HomeFragment.java`, `AddExpenseActivity.java`.
*   **Why Used**:
    *   **Explicit Intents**: To navigate between different screens (Activities), such as moving from the Dashboard to the "Add Expense" screen or opening the "Chart" activity.
    *   **Implicit Intents**: Used in the **Pop-up Menu** to enable the "Share" feature, allowing users to send expense details via external apps like WhatsApp or Email.

## 2. Fragments
*   **Where Used**: `HomeFragment`, `DashboardFragment`, `SettingsFragment`.
*   **Why Used**: To create a modular and responsive User Interface. Fragments allow the app to switch between different screens (Home, Dashboard, Settings) within a single Activity (`MainActivity`) using the Bottom Navigation Bar, providing a smoother and faster user experience than multiple Activities.

## 3. Layouts
*   **Where Used**: All XML files (e.g., `activity_main.xml`, `fragment_home.xml`, `item_expense.xml`).
*   **Why Used**:
    *   **CoordinatorLayout**: Manages complex interactions between child views, such as the Floating Action Button.
    *   **LinearLayout & RelativeLayout**: Arranges UI elements vertically or horizontally.
    *   **FrameLayout**: Acts as a container for swapping Fragments.
    *   **ScrollView**: Ensures the Settings screen is scrollable on smaller devices.
    *   **CardView**: Wraps items in `activity_add_expense.xml` and `fragment_settings.xml` to give a polished, material design look with shadows and rounded corners.

## 4. Styles and Themes
*   **Where Used**: `res/values/themes.xml`, `res/values/colors.xml`, `AndroidManifest.xml`.
*   **Why Used**:
    *   **Themes**: Defines the global look and feel of the app (e.g., `Theme.EpenseTracker`), ensuring consistency across all screens.
    *   **Styles**: Applied to specific UI elements (like Buttons or TextInputs) to reuse formatting attributes (color, font size, padding) without repeating code.
    *   **Colors**: Centralized color definitions (e.g., `@color/purple_500`) allow for easy global color changes (like Dark Mode support).

## 5. Progress Bar / Rating Bar / Seek Bar
*   **Where Used**: `SettingsFragment.java` and `fragment_settings.xml`.
*   **Why Used**:
    *   **Progress Bar**: Visually displays the "Monthly Budget Usage" percentage, giving users immediate feedback on their spending limit.
    *   **Rating Bar**: Provides an interactive 5-star interface for users to rate the application.
    *   **Seek Bar**: Allows users to intuitively slide to set a "Daily Limit Warning" value, which is more user-friendly than typing a number.

## 6. Spinners
*   **Where Used**: `AddExpenseActivity` (Category selection) and `SettingsFragment` (Currency selection).
*   **Why Used**: To provide a compact dropdown list that lets users select one option from a predefined set (e.g., "Food", "Transport") without taking up too much screen space.

## 7. Checkbox
*   **Where Used**: `SettingsFragment` ("Show Cents/Paisa").
*   **Why Used**: To allow users to toggle a binary option (Yes/No) independently of other settings.

## 8. Toggle Button
*   **Where Used**: `SettingsFragment` ("Sound ON/OFF").
*   **Why Used**: To provide a clear, physical-switch-like interface for enabling or disabling audio features or sound effects in the app.

## 9. Audio/Video Features
*   **Where Used**: `DashboardFragment.java` (`VideoView`).
*   **Why Used**:
    *   **Video**: A `VideoView` is implemented to stream a tutorial video directly within the app, demonstrating how to handle media playback.
    *   **Audio**: The structure for audio control is managed via the Toggle Button in settings.

## 10. Dialog Boxes
*   **Where Used**: `AddExpenseActivity` (`DatePickerDialog`), `SettingsFragment` (`AlertDialog`).
*   **Why Used**:
    *   **DatePickerDialog**: Provides a standard, user-friendly calendar interface for selecting dates.
    *   **AlertDialog**: Used for "About" information or critical confirmations, forcing the user to make a decision before proceeding.

## 11. Notifications
*   **Where Used**: `SettingsFragment.java`.
*   **Why Used**: To demonstrate how the app can send system-level alerts to the user (e.g., "Budget Exceeded" or reminders) even when the app is running in the background.

## 12. Toast
*   **Where Used**: Throughout the app (e.g., "Entry Added", "Deleted", "Copied").
*   **Why Used**: To provide brief, transient feedback to the user confirming that an action (like saving or deleting) was successful.

## 13. Menus (Option / Pop-up / Context)
*   **Where Used**: `MainActivity`, `HomeFragment`.
*   **Why Used**:
    *   **Option Menu**: (Top-right 3 dots) Provides access to global app actions like "About".
    *   **Context Menu**: (Long-press on Total Balance) Allows specific actions on a view, like "Copy to Clipboard".
    *   **Pop-up Menu**: (Click on List Item) Provides a list of actions (Delete, Share) specific to a single expense item, keeping the list UI clean.

## 14. Other Features
*   **SQLite Database**: Used for persistent local storage of all expense data.
*   **Custom View (PieChart)**: A custom-drawn view to visualize expense distribution, demonstrating advanced 2D graphics capabilities.
*   **RecyclerView**: Used for the efficient, scrollable list of expenses.
