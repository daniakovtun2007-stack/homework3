import java.util.Scanner;

public class Main13 {
    public static void main(String[] args) {
        Group group = new Group("Java-OOP-1");
        Scanner scanner = new Scanner(System.in);
        StudentInputReader reader = new StudentInputReader(scanner);

        try {
            reader.addStudentToGroup(group);
            reader.addStudentToGroup(group);

            group.sortStudentsByLastName();

            System.out.println("\nСтуденты группы после сортировки по фамилии:");
            for (Student s : group.getStudents()) {
                if (s != null) {
                    System.out.println(s);
                }
            }
        } catch (GroupOverflowException e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}