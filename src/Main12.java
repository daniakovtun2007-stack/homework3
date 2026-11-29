import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Main12 {
    public static void main(String[] args) {
        Cat cat = new Cat("Barsik", "Gray", 3);

        String data = cat.getDateToTextFile();
        File file = new File("cat.txt");

        try (PrintWriter printWriter = new PrintWriter(file)) {
            printWriter.println(data);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Данные сохранены в файл: " + file.getAbsolutePath());
    }
}