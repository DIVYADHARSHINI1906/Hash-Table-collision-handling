# 🔗 Hash Table (Collision Handling) in Java

![Language](https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=java)
![Data Structure](https://img.shields.io/badge/Data%20Structure-Hash%20Table-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen?style=for-the-badge)

---

## 📖 Overview

This project demonstrates the implementation of a **Hash Table** in **Java**, with collisions handled using **Separate Chaining** (each bucket holds a linked list of entries).

A Hash Table maps keys to values using a hash function. When two keys hash to the same bucket index, separate chaining stores both entries in a linked list at that index instead of overwriting data.

---

## ✨ Features

- ✅ Insert / Update key-value pair
- ✅ Get value by key
- ✅ Remove key-value pair
- ✅ Check if key exists
- ✅ Collision handling via Separate Chaining
- ✅ Display all buckets with their chained entries

---

## 🛠 Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Console Application

---

## 📂 Project Structure

```
HashTable/
│
├── HashTable.java   (Entry, HashTable, Main classes)
└── README.md
```

---

## 📊 How Collision Handling Works

```
Bucket 0: [apple -> 10]
Bucket 3: [banana -> 20] -> [melon -> 50]   <-- collision, chained
Bucket 5: [grape -> 30]
Bucket 6: [mango -> 40]
```

When `banana` and `melon` hash to the same bucket index, both entries are kept by linking them together instead of one overwriting the other.

---

## 🚀 How to Run

### Compile
```
javac HashTable.java
```

### Run
```
java Main
```

---

## ⏱ Time Complexity

| Operation        | Average Case | Worst Case (all collide) |
| ----------------- | ------------ | ------------------------- |
| Insert             | O(1)         | O(n)                       |
| Search             | O(1)         | O(n)                       |
| Delete             | O(1)         | O(n)                       |

---

## 📚 Concepts Covered

- Hashing & Hash Functions
- Collision Handling (Separate Chaining)
- Java Collections (LinkedList)
- Object-Oriented Programming
- Time Complexity Analysis

---

## 🎯 Learning Outcomes

After completing this project, you will understand:

- ✔️ How hash functions map keys to bucket indices
- ✔️ Why and how collisions occur
- ✔️ Separate chaining as a collision resolution strategy
- ✔️ Java implementation of a core data structure

---

## 👨‍💻 Author

**Divyadharshini B**
Computer Science and Engineering Student

---

## ⭐ If you found this project useful

Give this repository a ⭐ on GitHub!
