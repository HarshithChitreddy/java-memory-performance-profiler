# Java Memory Performance Profiler
A Java-based benchmarking tool that analyzes memory access patterns, caching effects, and data structure performance under controlled runtime experiments.

This profiler measures:
- The performance impact of `volatile` variables  
- Sequential vs random array access  
- Lookup efficiency across different data structures  

---

## 🔍 Features

### 🔹 Task 1 — Volatile vs Regular Variable Performance
Evaluates the cost of enforcing memory visibility by comparing:
- Normal variable updates  
- Updates to a `volatile` variable  

This highlights how CPU cache synchronization affects execution speed.

### 🔹 Task 2 — Memory Access Patterns
Benchmarks the difference between:
- Sequential access within the first 10% of an array  
- Random access within the last 10%  

Designed to demonstrate CPU caching and prefetching behavior.

### 🔹 Task 3 — Data Structure Lookup Performance
Compares lookup times for:
- `TreeSet` (balanced tree, O(log n))  
- `LinkedList` (sequential traversal, O(n))  

Shows how data structure choice affects performance at scale.

---

## 📁 Repository Structure
```
java-memory-profiler/
├── Memory.java          # Main program containing all benchmarking logic
├── output.txt           # Sample output from a benchmark run
└── .gitignore           # Excludes compiled .class files
```

---

## 🛠️ How to Compile & Run

### Compile
```bash
javac Memory.java
```

### Run
```bash
java Memory <size> <experiments> <seed>
```

### Example
```bash
java Memory 1000000 5 42
```

---

## ✅ Sample Output
```
Task 1
Regular: 0.00147 seconds
Volatile: 0.00444 seconds
Avg regular sum: -500000.00
Avg volatile sum: -500000.00

Task 2
Avg time to access known element: 3.39 nanoseconds
Avg time to access random element: 108.20 nanoseconds
Sum: -214709794142.40

Task 3
Avg time to find in set: 14783.00 nanoseconds
Avg time to find in list: 1117858.00 nanoseconds
```

---

## 🧠 What This Project Demonstrates
- Impact of CPU caching on sequential vs random memory access
- JVM warm-up and benchmarking using `System.nanoTime()`
- Overheads associated with `volatile` operations
- Data structure time complexity in real workloads
- JVM behavior under repeated, controlled experiments

---

## 👤 Author
**Harshith Reddy Chitreddy**
