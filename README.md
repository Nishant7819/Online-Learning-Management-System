Online Learning System (Single-File Java Project)
 ✅ Overview
 This project is a console-based Online Learning System implemented in a single Java file. It allows a user
 to: - Log in with a predefined username and password - View available courses - Enroll in a course - View
 enrolled courses - Exit the system
 This version does not use any database or external file storage — all data is stored in memory.

 .....
 🛠 Requirements
 To run this project, you need:
 1. Java Development Kit (JDK)
     Recommended: JDK 8 or higher
      Verify installation: 
      java-version
 2. A Java-compatible environment:
    You can run this program in: - VS Code - IntelliJ IDEA - Eclipse - Command Prompt / Terminal - Online
    compilers (JDoodle, OnlineGDB) - LeetCode Playground (yes, supported!)

......
 📁 Project Structure
 Since this is a single-file program, only one file exists: 
Main.java
 It contains: - The 
Utils
 OnlineLearningSystem class (public) - Supporting inner classes: 
Course , 
Student , 
1
▶
>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> How to Run the Project>>>>>>>>>>>>>>>>>>>>>>>>>>>
 Option <<<<<<<<<<<...1...>>>>>: Run in Terminal (Windows / Mac / Linux)
 1. Save the file as OnlineLearningSystem.java
2.  Open terminal and navigate to the file location
3.  Compile: 
    javac OnlineLearningSystem.java
4.  Run: 
     java OnlineLearningSystem



 Run: 
java OnlineLearningSystem
 Option<<<<<<<<<<<<<<<<<.. 2.....>>>>>: Run on LeetCode Playground
 1. Open LeetCode → Playground → Java
2.  Delete the default code
3.  Paste the entire Java program
4.  Change the class name to Main (because LeetCode requires this)
5.  Press Run

 Example: 
public class Main {
 // your full program code here
 }
 <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
 🔐 Default Login Credentials
 The program uses predefined login info: 
 Username: nishant
 Password: 1234
 You must enter these exactly to log in.

 ................................
� Features
 ✔ User Login System
........ Validates username and password.
 ✔ Display Available Courses
........ Example: - Java Programming - Data Structures - Web Development
 ✔ Enroll in a Course
....... The user can enroll in any available course.
 ✔ View Enrolled Courses
 ......Shows the list of all enrolled courses.
 ✔ User-Friendly Menu
 ......Simple and interactive console menu.
