# 🎓 Student Record Manager (Java — DSA Based)

A robust console-based application to manage student records, built with Java and fundamental **Data Structures and Algorithms (DSA)**.

## 🚀 Key Features
- **Add Student**: Prevents duplicate roll numbers.
- **Display Records**: Clean, table-like format with GPA/Grade calculation.
- **Search (DSA)**: Search by Name or Roll Number using **Linear Search**.
- **Sort (DSA)**:
  - **Selection Sort**: Used to sort students by Marks ($O(N^2)$ complexity).
  - **Built-in Sort**: Efficient alphabetical sorting.
- **Ranking System**: Quick access to the Top 3 students based on marks.
- **Persistence**: Saves and loads data automatically using Object Serialization (`students.dat`).
- **Validation**: Handles invalid inputs and maintains data integrity.

## 🧩 DSA Concepts Used

### 1. Arrays / ArrayList
We use `ArrayList` as the primary data structure for dynamic memory allocation. This allows the system to grow as more students are added without pre-defining the size.

### 2. Selection Sort
For sorting by marks, I implemented the **Selection Sort** algorithm.
- **How it works**: It repeatedly find the maximum element from the unsorted part and puts it at the beginning.
- **Complexity**: $O(N^2)$ for time, $O(1)$ for space.
- **Why?**: It demonstrates a fundamental understanding of in-place sorting and nested loop logic.

### 3. Linear Search
Used for finding students by Name or Roll Number.
- **Complexity**: $O(N)$.
- **Optimization Idea**: For larger datasets, sorting by Roll Number and using **Binary Search** ($O(\log N)$) would be the next step.

### 4. File I/O (Persistence)
Uses Java **Serialization** to save the state of the student list to a file, ensuring data isn't lost when the program closes.

## 🛠️ Project Structure
```text
src/
├── Main.java                # Entry point
├── com.student.model/
│   └── Student.java         # Data Model & Business Logic
├── com.student.service/
│   └── StudentManager.java   # Core Logic (DSA Implementation)
├── com.student.ui/
│   └── StudentUI.java       # User Interface & Input Validation
```

## ⚙️ How to Run
1. Navigate to the `src` folder.
2. Compile all files: `javac -d bin src/com/student/app/Main.java src/com/student/model/*.java src/com/student/service/*.java src/com/student/ui/*.java`
3. Run the program: `java -cp bin com.student.app.Main`
