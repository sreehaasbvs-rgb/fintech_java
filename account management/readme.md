# CLI Expense & Budget Tracker (`fintech_java / transactions`)

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Architecture](https://img.shields.io/badge/Architecture-Modular%20OOP-2563EB?style=for-the-badge)]()
[![Storage](https://img.shields.io/badge/Persistence-CSV%20File%20I%2FO-16A34A?style=for-the-badge)]()

A lightweight, zero-dependency **Command-Line Personal Finance & Budget Management System** built in pure Java. Designed around modular Object-Oriented design, in-memory collection indexing (`ArrayList` & `HashMap`), real-time category threshold alerts, and persistent CSV file storage.

---

## 🎥 Live CLI Demo

https://github.com/user-attachments/assets/923697de-378e-432f-9020-04fff101267f

---

## 🔍 Step-by-Step Insights (How It Works)

Below is the dynamic execution flow of the application—from historical data retrieval on startup to the real-time threshold check, O(n) id re-sequencing upon deletion, and safe file persistence.

![Step-by-Step Insights of the Java CLI Budget & Expense Tracker](image_5.png)

---

## Key Features

- **Expense & Income Ledger:** Record categorized financial transactions (`EXPENSE` / `INCOME`) with normalized uppercase categories, custom descriptions, and `java.time.LocalDate` timestamps.
- **Dynamic ID Re-Indexing:** Deleting any transaction automatically compacts and re-sequences remaining transaction IDs (`1, 2, 3...`) while syncing `Transaction.idCounter` to prevent sequence gaps.
- **Category Budget Caps & Real-Time Alerts:** Configure monthly spending limits per category and trigger immediate console alerts upon adding expenses:
  - `[WARNING]` at **80% – 99.9%** budget utilization.
  - `[ALERT]` at **100%+** budget overrun.
- **Monthly Financial Summaries:** Generate itemized month/year cash-flow reports displaying total income, total expenses, net balance, and category-by-category budget progress.
- **Zero-Database CSV Persistence:** Automatically serializes and reloads transactions (`transactions.csv`) and category limits (`budgets.csv`) using buffered file streams (`BufferedReader` / `BufferedWriter`).

---

## Directory Structure

```text
fintech_java/
└── transactions/
    ├── src/
    │   ├── Transaction.java         # Domain model with static auto-increment ID & normalized fields
    │   ├── BudegetManager.java      # Core business logic, ArrayList/HashMap state & budget alerts
    │   ├── FileStorageManager.java  # CSV serialization/deserialization & ID counter synchronization
    │   └── Main.java                # Interactive CLI menu, input validation & auto-save loop
    ├── transactions.csv             # Auto-generated persistent ledger of transactions
    ├── budgets.csv                  # Auto-generated category spending limits
    ├── image_5.png                  # Project Architecture and flow infographic
    └── README.md
