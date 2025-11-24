import java.util.*;

public class OnlineLearningManagementSystem {

    // ---------- DATA MODELS ----------
    static class User {
        String username, password, role;
        User(String u, String p, String r) {
            username = u; password = p; role = r;
        }
    }

    static class Course {
        int id;
        String name, teacher;
        ArrayList<String> materials = new ArrayList<>();
        ArrayList<String> assignments = new ArrayList<>();
        Course(int id, String name, String teacher){
            this.id = id;
            this.name = name;
            this.teacher = teacher;
        }
    }

    // ---------- SAMPLE DATA ----------
    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Course> courses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== ONLINE LEARNING SYSTEM =====");

        // Let user create their own login details
        System.out.println("\n--- Create Your Account ---");
        System.out.print("Enter Username: ");
        String newUser = sc.nextLine();

        System.out.print("Enter Password: ");
        String newPass = sc.nextLine();

        // User chooses role
        System.out.print("Enter Role (student/teacher): ");
        String newRole = sc.nextLine().toLowerCase();

        if(!newRole.equals("student") && !newRole.equals("teacher")) {
            System.out.println("Invalid role! Defaulting to student.");
            newRole = "student";
        }

        users.add(new User(newUser, newPass, newRole));

        // Default teacher account (for course creation)
        users.add(new User("teacher1", "111", "teacher"));

        // Sample courses
        courses.add(new Course(1, "Java Programming", "teacher1"));
        courses.add(new Course(2, "DBMS", "teacher1"));
        courses.add(new Course(3, "Data Structures", "teacher1"));

        System.out.println("\nAccount created successfully!");
        System.out.println("Now Login to Continue.\n");

        User logged = login();

        if(logged == null){
            System.out.println("Login failed. Exiting...");
            return;
        }

        if(logged.role.equals("student"))
            studentMenu(logged);
        else
            teacherMenu(logged);
    }

    // ---------- LOGIN SYSTEM ----------
    static User login(){
        System.out.print("\nEnter Username: ");
        String u = sc.nextLine();

        System.out.print("Enter Password: ");
        String p = sc.nextLine();

        for(User usr : users){
            if(usr.username.equals(u) && usr.password.equals(p))
                return usr;
        }
        return null;
    }

    // ---------- STUDENT MENU ----------
    static void studentMenu(User user){
        while(true){
            System.out.println("\n===== STUDENT DASHBOARD =====");
            System.out.println("1. View Courses");
            System.out.println("2. View Course Materials");
            System.out.println("3. Submit Assignment");
            System.out.println("4. Logout");
            System.out.print("Choose: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch(ch){
                case 1: viewCourses(); break;
                case 2: viewMaterials(); break;
                case 3: submitAssignment(); break;
                case 4: System.out.println("Logged out."); return;
                default: System.out.println("Invalid!");
            }
        }
    }

    // ---------- TEACHER MENU ----------
    static void teacherMenu(User user){
        while(true){
            System.out.println("\n===== TEACHER DASHBOARD =====");
            System.out.println("1. View Courses");
            System.out.println("2. Upload Study Material");
            System.out.println("3. Create Assignment");
            System.out.println("4. Logout");
            System.out.print("Choose: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch(ch){
                case 1: viewCourses(); break;
                case 2: uploadMaterial(); break;
                case 3: createAssignment(); break;
                case 4: System.out.println("Logged out."); return;
                default: System.out.println("Invalid!");
            }
        }
    }

    // ---------- COMMON FUNCTIONS ----------
    static void viewCourses(){
        System.out.println("\n=== Available Courses ===");
        for(Course c : courses){
            System.out.println(c.id + ". " + c.name + " (Teacher: " + c.teacher + ")");
        }
    }

    static Course getCourseById(int id){
        for(Course c : courses){
            if(c.id == id) return c;
        }
        return null;
    }

    static void viewMaterials(){
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Course c = getCourseById(id);
        if(c == null){
            System.out.println("Invalid Course.");
            return;
        }

        System.out.println("\n=== Materials for " + c.name + " ===");
        if(c.materials.isEmpty()){
            System.out.println("No materials uploaded yet.");
        } else {
            for(String m : c.materials){
                System.out.println("- " + m);
            }
        }
    }

    static void uploadMaterial(){
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Course c = getCourseById(id);
        if(c == null){
            System.out.println("Invalid Course.");
            return;
        }

        System.out.print("Enter material name: ");
        String m = sc.nextLine();
        c.materials.add(m);

        System.out.println("Material uploaded successfully!");
    }

    static void createAssignment(){
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Course c = getCourseById(id);
        if(c == null){
            System.out.println("Invalid Course.");
            return;
        }

        System.out.print("Enter assignment topic: ");
        String a = sc.nextLine();
        c.assignments.add(a);

        System.out.println("Assignment created!");
    }

    static void submitAssignment(){
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Course c = getCourseById(id);
        if(c == null){
            System.out.println("Invalid Course.");
            return;
        }

        System.out.print("Enter assignment submission text: ");
        String s = sc.nextLine();

        System.out.println("Assignment submitted successfully!");
    }
}