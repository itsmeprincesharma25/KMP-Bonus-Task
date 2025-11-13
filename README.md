# KMP String Matching Algorithm – Bonus Task

## 📌 Overview

This project implements the **Knuth–Morris–Pratt (KMP)** string matching algorithm from scratch in Java. It is part of the Bonus Task for the Design and Analysis of Algorithms course. The repository includes:

* A clean, human-friendly implementation of KMP
* Test cases covering short, medium, and long strings
* A detailed report (REPORT.md)
* Optional extensions such as JUnit tests and diagrams

---

## 📁 Project Structure

```
BonusTask/
├── pom.xml
├── README.md
├── REPORT.md
├── src/
│   ├── main/java/bonus/KMPMatcher.java
│   └── test/java/bonus/TestKMP.java
└── docs/ (optional)
    └── diagrams/
```

---

## 🚀 How KMP Works (Short Summary)

The KMP algorithm improves pattern searching by avoiding repeated scanning of characters. It uses a helper array called **LPS (Longest Prefix Suffix)** to skip unnecessary comparisons and achieve linear time complexity.

* Preprocessing (LPS Array): **O(m)**
* Pattern Searching: **O(n)**
* Total Complexity: **O(n + m)**

Where:

* `n` = length of text
* `m` = length of pattern

---

## 🧪 Test Cases Included

### ✔ Short Test

* Text: `ababcababa`
* Pattern: `aba`
* Output: `[0, 5, 7]`

### ✔ Medium Test

* Text: `THIS IS A TEST TEXT`
* Pattern: `TEST`
* Output: `[10]`

### ✔ Long Test

* 2001-character text and 501-character pattern
* Output: `[500]`

---

## ▶️ How to Run

### **Using IntelliJ IDEA**

1. Open the project
2. Navigate to: `src/test/java/bonus/TestKMP.java`
3. Right-click → **Run 'TestKMP.main()'**

### **Using Terminal**

```
mvn clean compile
mvn exec:java -Dexec.mainClass="bonus.TestKMP"
```

*(Add exec plugin if required)*

---

## 📖 Report

The detailed report explaining implementation, tests, and complexity is in:

```
REPORT.md
```

---

## 🛠 Future Enhancements

* Add JUnit test suite (coming next)
* Add visual diagrams explaining LPS and matching steps
* Add screenshots of outputs

---

## 🧑‍💻 Author

Prince Sharma – Bonus Task, DAA Kazak

---

## 📎 License

This project is for academic use and demonstration only.
