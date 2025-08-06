# 🎓 Java Assignment 2 — GEC Fest Event Participation Management

This repository contains a Java assignment project for managing student participation in **Coding Contests** and **Cultural Programs** as part of a fictional **GEC Fest**. It demonstrates the use of **abstract classes**, **inheritance**, and **object-oriented design** principles.


## 📦 Package: `gecfest`

### 📁 Class Structure

gecfest/
├── College.java # Abstract class with college details
├── CodingContestRegistration.java # Handles coding event participants
├── CulturalPrograms.java # Handles cultural event participants
└── EventParticipantsDetails.java # Main class to display both events



## 🧾 Class Overview

### 🔹 `College` *(abstract class)*
- **Fields**:
  - `collegeName` (String)
  - `address` (String)
  - `code` (String)
- **Method**:
  - `abstract void display()`

### 🔹 `CodingContestRegistration` *(extends College)*
- Reads and displays:
  - Student No
  - Name
  - Address
  - Email
  - Mobile Number
  - College Info

### 🔹 `CulturalPrograms` *(extends College)*
- Same structure and behavior as `CodingContestRegistration`

### 🔹 `EventParticipantsDetails` *(main class)*
- Creates instances of both event classes and calls their `display()` methods.


## 💻 How to Compile and Run

### 🧩 Compile

1️⃣ Compile College.java

javac -d . gecfest\College.java
-d . tells Java to place the .class file in the correct package directory.

2️⃣ Compile CodingContestRegistration.java

javac -d . gecfest\CodingContestRegistration.java
3️⃣ Compile CulturalPrograms.java

javac -d . gecfest\CulturalPrograms.java
4️⃣ Compile EventParticipantsDetails.java

javac -cp . EventParticipantsDetails.java
-cp . sets the classpath to the current directory so it can find the gecfest package.

5️⃣ Run the Program

java -cp . EventParticipantsDetails

💡 Optional Tips
If you have all source files ready, you can also compile everything at once:

javac -d . gecfest\*.java EventParticipantsDetails.java

⚠️ Make sure you're in the root directory (the one containing the gecfest/ folder).
## 🖼️ Output Screenshot

Below is the sample output of the program after running `EventParticipantsDetails.java`:

![Event Output](images/image.png)


📚 Concepts Demonstrated
Abstract Classes

Inheritance

Polymorphism (through display() method)

Encapsulation

Package organization

🚀 Example Use Case
This structure can be extended for real-world applications like:

College fest registration systems

Event participation tracking platforms

Multi-event educational portals

📝 License
This project is open-source under the MIT License.

👩‍💻 Author
Vidya Rani Elchuri

GitHub: @VidyaRani53