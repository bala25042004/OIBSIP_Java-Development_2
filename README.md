---

# Online Examination System

## Project Overview

The **Online Examination System** is a Java-based console application that allows users to take timed exams, update their profile, and manage authentication. This project simulates an online test environment for practice and learning purposes.

---

## Features

* **User Authentication**

  * Login with username and password.
  * Multiple users can be added in the system (stored in a `HashMap`).

* **Profile Management**

  * Update profile name.
  * Change password.

* **Timed Exams**

  * Exams automatically submit when time runs out.
  * Multiple-choice questions (A, B, C, D).
  * User score is calculated at the end of the exam.

* **Console-based Menu**

  * Options include Start Exam, Update Profile, and Logout.

---

## Technologies Used

* **Java SE** for core logic.
* **Timer & TimerTask** for countdown functionality.
* **HashMap** for user management.
* **Scanner** for user input.

---

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/bala25042004/OIBSIP_Java-Development_2.git
   ```
2. Navigate to the project folder:

   ```bash
   cd OIBSIP_Java-Development_2
   ```
3. Compile the program:

   ```bash
   javac OnlineExamination.java
   ```
4. Run the program:

   ```bash
   java OnlineExamination
   ```

---

## Default User

```
Username: student
Password: pass123
Profile Name: Balasundharam J
```

---

## Usage

1. **Login** with your username and password.
2. **Main Menu**

   * Start Exam → Begin a timed exam.
   * Update Profile → Edit your name or password.
   * Logout → Exit the session.
3. **During Exam**

   * Enter answers as **A, B, C, or D**.
   * Exam auto-submits when time is up.
4. **After Exam**

   * View your score and return to the main menu.

---

## Sample Questions

1. What is the capital of France?

   * A. Berlin
   * B. Madrid
   * C. Paris ✅
   * D. Rome

2. Which planet is known as the Red Planet?

   * A. Earth
   * B. Mars ✅
   * C. Jupiter
   * D. Venus

3. What is the main component of the sun?

   * A. Oxygen
   * B. Helium
   * C. Hydrogen ✅
   * D. Carbon

---

## Future Enhancements

* Add database support for storing multiple users and exams.
* Support dynamic questions from external files.
* Implement a GUI using JavaFX.
* Include multiple exam categories and levels.
* Keep a history of results for each user.

---

## Author

**Balasundharam J** – Student
[GitHub Repository](https://github.com/bala25042004/OIBSIP_Java-Development_2)

---
