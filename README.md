# Student Management System (Java Swing + JDBC + MySQL)

A desktop application with Register, Login, Dashboard menu bar, Student CRUD and Search,
built as per the given SRS.

## Project structure
```
StudentManagementSystem/
├── database/schema.sql      <- run this in MySQL first
├── lib/                     <- put mysql-connector-j-x.x.x.jar here
├── src/
│   ├── Main.java            <- program starts here
│   ├── db/DBConnection.java <- MySQL connection (edit user/password here)
│   ├── model/               <- User, Student (plain data classes)
│   ├── dao/                 <- UserDAO, StudentDAO (all JDBC / SQL code)
│   ├── util/                <- Validator, PasswordUtil (SHA-256)
│   └── ui/                  <- LoginFrame, RegisterFrame, DashboardFrame,
│                               StudentPanel, SearchPanel (Swing screens)
├── compile_and_run.bat      <- Windows
└── compile_and_run.sh       <- Linux / macOS
```

## How to run
1. Install JDK 8+ and MySQL Server.
2. Open MySQL and run `database/schema.sql` (creates `student_db`, `users`, `students`).
3. Download MySQL Connector/J (https://dev.mysql.com/downloads/connector/j/ -> "Platform Independent"),
   and copy the `mysql-connector-j-*.jar` file into the `lib` folder.
4. Open `src/db/DBConnection.java` and set your MySQL USER and PASSWORD.
5. Double-click `compile_and_run.bat` (Windows) or run `./compile_and_run.sh` (Linux/macOS).

(Or open the folder in Eclipse / IntelliJ / NetBeans, add the jar to the build path, run `Main`.)

## How to use
1. Click **Register**, create an account. 2. **Login**.
3. Menu **Student > Add Student**: add, click a row to select it, then Update / Delete.
4. Menu **Search > Search Student**: search by Student ID, Name or Course.
5. Menu **File > Logout / Exit**, **Help > About Application**.

## SRS requirements covered
| SRS item | Where |
|---|---|
| Register with username/email/password, mandatory checks, no duplicates | RegisterFrame, UserDAO |
| Passwords stored securely | PasswordUtil (SHA-256 hash) |
| Login with error messages, redirect to dashboard | LoginFrame |
| Dashboard shows logged-in user, menu bar, logout | DashboardFrame |
| Menu: File(Logout, Exit), Student(Add), Search, Help(About) | DashboardFrame |
| Menu not reachable before login | Menu exists only in DashboardFrame |
| Student CRUD, table view, delete confirmation | StudentPanel, StudentDAO |
| Search by ID / Name / Course, "no records" message | SearchPanel, StudentDAO |
| SQL injection prevention | PreparedStatement everywhere |
| Exceptions / DB failure handled gracefully | try/catch with dialog boxes |
| Layered architecture (UI / logic / data access) | ui, util+model, dao+db |

## Note on the SRS database section
Section 6.2 of the SRS lists `record_id`, `name`, `description`, `created_date` under the students
table. These look like a copy-paste mistake (a second primary key and a duplicate `name`), and
they are not used by any feature, so the `students` table contains only the six attributes from
section 3.4.
