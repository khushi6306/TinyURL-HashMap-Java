# 🔗 TinyURL System (Java)

## 🚀 Overview

This project implements a TinyURL-like URL shortening service using core Java and Data Structures.
It converts long URLs into short, unique links and supports retrieval along with analytics.

---

## ✨ Features

* 🔹 URL Shortening using Base62 Encoding
* 🔹 Collision Handling using Chaining (HashMap)
* 🔹 Duplicate URL Prevention
* 🔹 Click Analytics (tracks number of accesses)
* 🔹 Encode & Decode functionality

---

## 🛠️ Tech Stack

* Java
* HashMap (Data Structures)

---

## ⚙️ How It Works

* Long URLs are converted into short keys using Base62 encoding
* A HashMap is used to store mappings between short and long URLs
* Collisions are handled using chaining (List of Pairs)
* Click count is tracked every time a short URL is accessed

---

## ▶️ How to Run

```bash
javac *.java
java Main
```

---

## 📌 Example Output

Short URL: http://tiny.url/a
Original URL: https://google.com
Clicks: 3

---

## 📚 Concepts Used

* Hashing
* Collision Handling (Chaining)
* Data Structures (HashMap, List)
* Encoding Techniques (Base62)

---

## 👩‍💻 Author

Khushi Yadav
