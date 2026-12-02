# FinTech Java — CLI Expense & Budget Tracker

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Architecture](https://img.shields.io/badge/Architecture-Modular%20OOP-2563EB?style=for-the-badge)]()
[![Storage](https://img.shields.io/badge/Persistence-CSV%20File%20I%2FO-16A34A?style=for-the-badge)]()

A lightweight, zero-dependency **Command-Line Personal Finance & Budget Management System** built in pure Java. Designed around clean Object-Oriented principles, in-memory collection indexing (`ArrayList` & `HashMap`), real-time spending threshold alerts, and persistent CSV file storage.

---

## Key Features

- **Expense & Income Tracking:** Record categorized financial transactions (`EXPENSE` / `INCOME`) with normalized categories, custom descriptions, and `java.time.LocalDate` timestamps.
- **Dynamic ID Re-Indexing:** Deleting any transaction automatically compacts and re-sequences remaining transaction IDs (`1, 2, 3...`) while syncing the static ID counter to prevent sequence gaps.
- **Category Budget Caps & Real-Time Alerts:** Configure monthly spending limits per category and receive immediate console alerts upon logging expenses:
  - `[WARNING]` at **80% – 99.9%** budget utilization.
  - `[ALERT]` at **100%+** budget overrun.
- **Monthly Financial Summaries:** Generate itemized month/year cash-flow reports displaying total income, total expenses, net balance, and category-by-category budget utilization.
- **Zero-Database CSV Persistence:** Automatically serializes and reloads transactions (`transactions.csv`) and category limits (`budgets.csv`) using buffered file streams (`BufferedReader` / `BufferedWriter`).

---

## Project Architecture

```text
fintech_java/
├── src/
│   ├── Transaction.java         # Domain model with static auto-increment ID & normalized fields
│   ├── BudegetManager.java      # Core business logic, ArrayList/HashMap state & budget alerts
│   ├── FileStorageManager.java  # CSV serialization/deserialization & ID counter synchronization
│   └── Main.java                # Interactive CLI menu, input validation & auto-save loop
├── transactions.csv             # Auto-generated persistent ledger of transactions
├── budgets.csv                  # Auto-generated category spending limits
└── README.md
