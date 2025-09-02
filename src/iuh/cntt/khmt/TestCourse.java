package iuh.cntt.khmt;

import java.util.List;
import java.util.Scanner;


/**
 * @description:  TestCourse.java
 * @author:       Lê Phạm Gia Long - 24657011
 * @version:      1.0
 * @created:      2 thg 9, 2025 09:07:20
 */

public class TestCourse {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        CourseList list = new CourseList(5);  // mảng động ban đầu size = 5
        seed(list);  // thêm sẵn vài môn test

        while (true) {
            showMenu();
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1": addCourse(list); break;
                    case "2": listCourses(list); break;
                    case "3": removeCourse(list); break;
                    case "4": findById(list); break;
                    case "5": findByTitle(list); break;
                    case "6": findByDepartment(list); break;
                    case "7": sortByTitle(list); break;
                    case "8": findMaxCredit(list); break;
                    case "9": topDepartment(list); break;
                    case "0": System.out.println("Bye!"); return;
                    default: System.out.println("Invalid choice.");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println("===== COURSE MENU =====");
        System.out.println("1. Add a course");
        System.out.println("2. List all courses");
        System.out.println("3. Remove a course by ID");
        System.out.println("4. Find a course by ID");
        System.out.println("5. Find courses by title (contains)");
        System.out.println("6. Find courses by department");
        System.out.println("7. Sort courses by title");
        System.out.println("8. Find course(s) with max credit");
        System.out.println("9. Find department with most courses");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }

    private static void addCourse(CourseList list) {
        System.out.print("ID (>=3, chữ hoặc số): ");
        String id = sc.nextLine();
        System.out.print("Title (không rỗng): ");
        String title = sc.nextLine();
        System.out.print("Credit (>0): ");
        int credit = Integer.parseInt(sc.nextLine());
        System.out.print("Department: ");
        String dept = sc.nextLine();

        list.add(new Course(id, title, credit, dept));
        System.out.println("Added successfully.");
    }

    private static void listCourses(CourseList list) {
        System.out.println(CourseList.header());
        for (Course c : list.getAll()) System.out.println(c);
        if (list.size() == 0) System.out.println("(empty)");
    }

    private static void removeCourse(CourseList list) {
        System.out.print("Enter ID to remove: ");
        String id = sc.nextLine();
        list.removeById(id);
        System.out.println("Removed.");
    }

    private static void findById(CourseList list) {
        System.out.print("Enter ID to find: ");
        String id = sc.nextLine();
        Course c = list.findById(id);
        if (c == null) System.out.println("Not found");
        else {
            System.out.println(CourseList.header());
            System.out.println(c);
        }
    }

    private static void findByTitle(CourseList list) {
        System.out.print("Keyword in title: ");
        String kw = sc.nextLine();
        List<Course> rs = list.findByTitleContains(kw);
        if (rs == null) System.out.println("No match");
        else {
            System.out.println(CourseList.header());
            rs.forEach(System.out::println);
        }
    }

    private static void findByDepartment(CourseList list) {
        System.out.print("Department: ");
        String d = sc.nextLine();
        List<Course> rs = list.findByDepartment(d);
        if (rs == null) System.out.println("No match");
        else {
            System.out.println(CourseList.header());
            rs.forEach(System.out::println);
        }
    }

    private static void sortByTitle(CourseList list) {
        List<Course> sorted = list.sortByTitle();
        System.out.println(CourseList.header());
        sorted.forEach(System.out::println);
    }

    private static void findMaxCredit(CourseList list) {
        List<Course> rs = list.findMaxCreditCourses();
        if (rs.isEmpty()) System.out.println("Empty list");
        else {
            System.out.println("Max credit = " + rs.get(0).getCredit());
            System.out.println(CourseList.header());
            rs.forEach(System.out::println);
        }
    }

    private static void topDepartment(CourseList list) {
        String dep = list.findTopDepartment();
        System.out.println(dep == null ? "Empty list" : ("Top department: " + dep));
    }

    private static void seed(CourseList list) {
        try {
            list.add(new Course("PRJ101", "Java Project", 3, "IT"));
            list.add(new Course("DBI202", "Database Systems", 3, "IT"));
            list.add(new Course("MAT101", "Calculus I", 4, "Math"));
        } catch (Exception ignore) {}
    }
}

