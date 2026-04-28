# E-Commerce Concurrency System

## Overview

The **E-Commerce Concurrency System** is a Java-based Operating Systems project designed to simulate a real-world multi-user online shopping platform where multiple customers place orders simultaneously while sharing the same product inventory.

In large-scale e-commerce platforms such as Amazon, Flipkart, or Meesho, thousands of users may attempt to purchase the same product at the same time. Without proper synchronization, this can cause **race conditions, incorrect stock updates, and data inconsistency**.

This project solves that problem by implementing **multithreading, product-level locking, waiting queues**, and **dynamic restocking** to ensure that concurrent transactions are handled safely and efficiently.

The system demonstrates how important Operating Systems concepts such as **threads, critical sections, mutual exclusion and shared resource synchronization** are applied in real-world backend systems.

---

# Key Objectives

- Simulate multiple users placing orders concurrently
- Prevent race conditions during shared inventory updates
- Ensure stock values never become negative
- Implement realistic payment failure handling
- Manage pending orders using a waiting queue
- Simulate warehouse/admin restocking
- Generate final analytics and system reports
- Demonstrate practical use of OS synchronization concepts

---

# Features

## Core Functional Features

- Multi-threaded user simulation
- Parallel order placement
- Shared inventory management
- Product-level locking using `ReentrantLock`
- Safe stock deduction during concurrent orders
- Payment success / failure simulation
- Automatic waiting queue for unavailable stock
- Dynamic admin restocking thread
- Revenue tracking
- Final inventory analytics
- Data consistency validation

---

## Advanced Simulation Features

- Randomized user order behavior
- Random product selection
- Random quantity generation
- Random payment failures
- Concurrent admin and user execution
- Automatic pending order processing after restock

---

# Technologies Used

| Technology | Purpose |
|----------|---------|
| Java | Core programming language |
| Multithreading | Simulate multiple users simultaneously |
| ReentrantLock | Synchronization and thread safety |
| Java Collections | Product storage and waiting queues |
| OOP Principles | Modular design |

---

# Operating Systems Concepts Demonstrated

This project strongly aligns with Operating Systems coursework.

## Threads

Each customer is represented as an independent thread.

Example:

User-1 Thread
User-2 Thread
User-3 Thread