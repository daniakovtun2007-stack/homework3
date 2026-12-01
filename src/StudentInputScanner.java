import java.util.Scanner;

public class StudentInputReader {
    private final Scanner scanner;

    public StudentInputReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public StudentInputReader() {
        this(new Scanner(System.in));
    }

    public Student readStudent(String groupName) {
        System.out.print("Введите имя студента: ");
        String name = scanner.nextLine().trim();

        System.out.print("Введите фамилию студента: ");
        String lastName = scanner.nextLine().trim();

        Gender gender = readGender();
        int id = readInt("Введите ID (номер зачётки) студента: ");

        return new Student(name, lastName, gender, id, groupName);
    }

    public void addStudentToGroup(Group group) throws GroupOverflowException {
        Student student = readStudent(group.getGroupName());
        group.addStudent(student);
    }

    private Gender readGender() {
        while (true) {
            System.out.print("Введите пол (MALE / FEMALE или М / Ж): ");
            String input = scanner.nextLine().trim().toUpperCase();
            switch (input) {
                case "MALE":
                case "M":
                case "М":
                    return Gender.MALE;
                case "FEMALE":
                case "F":
                case "Ж":
                    return Gender.FEMALE;
                default:
                    System.out.println("Некорректный ввод пола. Попробуйте снова.");
            }
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число!");
            }
        }
    }
}