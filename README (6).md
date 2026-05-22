# Student Management System — Java

A console-based Student Management System built in Java demonstrating core Object-Oriented Programming concepts.

---

## Features

- Add a new student (ID, Name, CGPA)
- View all students in a formatted table
- Search student by ID
- Delete student by ID
- Input validation and duplicate ID check

---

## Concepts Used

| Concept | Where Used |
|---|---|
| Classes & Objects | `Student` class, `StudentManager` class |
| Encapsulation | Private fields with getters and setters in `Student` |
| ArrayList | Dynamic student storage in `StudentManager` |
| Lambda Expression | `removeIf(s -> s.getId() == id)` in delete |
| Exception Handling | Try-catch for invalid inputs |
| Switch Statement | Menu navigation in `Main` |

---

## Project Structure

```
student-management-java/
├── src/
│   ├── Student.java         # Student model class
│   ├── StudentManager.java  # Business logic — add, view, search, delete
│   └── Main.java            # Entry point — menu and user interaction
└── README.md
```

---

## How to Run

### Prerequisites
- Java JDK 8 or above installed
- Check with: `java -version`

### Steps

**1. Clone the repository**
```bash
git clone https://github.com/YOUR_USERNAME/student-management-java.git
cd student-management-java/src
```

**2. Compile all Java files**
```bash
javac *.java
```

**3. Run the program**
```bash
java Main
```

---

## Sample Output

```
=========================================
     STUDENT MANAGEMENT SYSTEM
=========================================

----- MENU -----
1. Add Student
2. View All Students
3. Search Student by ID
4. Delete Student
5. Exit
Enter your choice: 1

Enter Student ID: 101
Enter Student Name: Rahul Sharma
Enter CGPA (0.0 - 10.0): 8.5
Student added successfully!

Enter your choice: 2

+----+----------------------+------+
| ID | Name                 | CGPA |
+----+----------------------+------+
| 101| Rahul Sharma         | 8.50 |
+----+----------------------+------+
Total students: 1
```

---

## What I Would Add Next

- **MySQL database** — so student data persists after the program closes
- **File handling** — save/load students from a `.txt` or `.csv` file
- **GUI** — build a desktop interface using JavaFX
- **Sorting** — sort students by CGPA or name
- **Update feature** — edit student details

---

## Why ArrayList?

`ArrayList` is dynamic — no need to predefine the number of students. A regular array requires a fixed size at creation, which isn't practical for a management system where students are added and removed at runtime.

---

## Author

**Your Name**  
B.Tech CSE | [LinkedIn](https://linkedin.com/in/your-profile) | [GitHub](https://github.com/your-username)
