 # Java Recursion Programs – Lab Assignment 03

![Java](https://img.shields.io/badge/Language-Java-red)
![OOP](https://img.shields.io/badge/Concept-Recursion-blue)
![Status](https://img.shields.io/badge/Assignment-Completed-green)

## 📌 Overview

This repository contains Java programs that demonstrate the concept of **Recursion** in programming.
These programs were developed as part of the **Object Oriented Programming (OOP) Lab Assignment 03**.

Recursion is a technique where a method calls itself to solve smaller instances of a problem until a **base case** is reached.

---

## 👨‍🎓 Student Information

**Name:** Syed Muhammad Jon Ali Shah
**Course:** Object Oriented Programming
**Assignment:** Lab Assignment 03 – Recursion

---

## 📚 Tasks Included

### 1️⃣ Sum of Natural Numbers

Calculate the sum of the first **N natural numbers** using recursion.

### 2️⃣ Factorial of a Number

Compute the **factorial** of a number using recursive calls.

Example

```
factorial(4) = 4 × 3 × 2 × 1 = 24
```

---

### 3️⃣ Power of a Number

Calculate **x^y** using recursion.

Example

```
power(2,3) = 2 × 2 × 2 = 8
```

---

### 4️⃣ Fibonacci Series

Generate Fibonacci numbers recursively.

Example

```
0 1 1 2 3 5 8
```

---

### 5️⃣ Reverse a Number

Reverse the digits of a number using recursion.

Example

```
Input: 1234
Output: 4321
```

---

### 6️⃣ Palindrome Check

Check whether a number is a **palindrome**.

Example

```
121 → Palindrome
123 → Not Palindrome
```

---

### 7️⃣ Reverse a String

Reverse a string using recursion without built-in functions.

Example

```
Input: Hello
Output: olleH
```

---

## 🧠 Recursion Flow (Example)

Factorial Recursion Stack

```
factorial(4)
   ↓
4 * factorial(3)
        ↓
     3 * factorial(2)
             ↓
          2 * factorial(1)
                ↓
              return 1
```

Returning values

```
factorial(2) = 2
factorial(3) = 6
factorial(4) = 24
```

---

## 💻 How to Run

Compile the Java program

```
javac task01.java
```

Run the program

```
java task01
```

---

## 📂 Project Structure

```
Java-Recursion-Assignment
│
├── task01.java
├── task02.java
├── task03.java
├── task04.java
├── task05.java
├── task06.java
├── task07.java
│
└── README.md
```

---

## 🎯 Learning Outcomes

After completing this assignment:

* Understanding the **Recursion concept**
* Learning **Base Case vs Recursive Case**
* Understanding **Function Call Stack**
* Implementing recursion in **Java**

---

## ✨ Author

**Syed Muhammad Jon Ali Shah**

BS Software Engineering Student
