# Bonus Task Report: Implementation of the KMP String Matching Algorithm

## 1. Introduction

This report presents the implementation and analysis of the **Knuth–Morris–Pratt (KMP)** string matching algorithm in Java. The goal of this bonus task is to implement a string-searching algorithm from scratch, test it on multiple input strings of varying lengths, analyze its performance, and maintain a clean, well-documented codebase.

---

## 2. Algorithm Overview

The **KMP algorithm** improves over naive pattern searching by avoiding unnecessary comparisons. It precomputes an auxiliary structure called the **LPS (Longest Prefix Suffix) array**, which allows the pattern to shift efficiently when mismatches occur.

### Key Components

* **LPS Array:** Stores lengths of the longest prefix that is also a suffix for every prefix of the pattern.
* **Search Procedure:** Uses two pointers (for text and pattern). On mismatch, instead of resetting, it uses the LPS array to decide the next valid comparison.

---

## 3. Test Cases and Observations

### **A. Short Test**

* **Text:** `ababcababa`
* **Pattern:** `aba`
* **Output:** `[0, 5, 7]`
* **Observation:** Detects overlapping matches correctly.

### **B. Medium Test**

* **Text:** `THIS IS A TEST TEXT`
* **Pattern:** `TEST`
* **Output:** `[10]`
* **Observation:** Finds the pattern in a typical sentence with spacing.

### **C. Long Test**

* **Text:** `1000 × 'a' + 'b' + 1000 × 'a'`
* **Pattern:** `500 × 'a' + 'b'`
* **Output:** `[500]`
* **Observation:** Demonstrates efficiency on large repetitive inputs.

---

## 4. Time and Space Complexity

### **Time Complexity**

* **Preprocessing (LPS computation):** `O(m)`
* **Pattern Search:** `O(n)`
* **Total:** `O(n + m)`

### **Space Complexity**

* **Auxiliary LPS array:** `O(m)`
* **Match results:** `O(k)` where `k` is the number of matched indices

---

## 5. Conclusion

The KMP algorithm was successfully implemented with clear, human-friendly comments and structure. It performs consistently across short, medium, and long test inputs. The project structure follows Maven standards, and the implementation is ready to be extended with unit tests and hosted on GitHub.

---

## 6. Files Implemented

* `KMPMatcher.java` — Core algorithm
* `TestKMP.java` — Demonstration tests

Further sections such as README, GitHub instructions, diagrams, and JUnit tests will be added in subsequent steps as requested.
