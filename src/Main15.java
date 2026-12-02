import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите номер месяца: ");
        int monthNumber = scanner.nextInt();
        scanner.nextLine(); // очищаем перевод строки после nextInt()

        Month month = Month.fromNumber(monthNumber);
        Season season = month.getSeason();

        System.out.println(month.getRussianName() + ": " + formatDays(month.getDays())
                + ", время года — " + season.getRussianName());
        System.out.println("Следующий месяц: " + month.next().getRussianName());
        System.out.println("Совет: " + getClothingAdvice(season));

        System.out.print("Введите время года: ");
        String seasonInput = scanner.nextLine().trim().toUpperCase();
        Season requestedSeason = Season.valueOf(seasonInput);

        List<String> matchingMonths = new ArrayList<>();
        for (Month m : Month.values()) {
            if (m.getSeason() == requestedSeason) {
                matchingMonths.add(m.getRussianName());
            }
        }

        System.out.println(formatSeasonMonthsLabel(requestedSeason) + ": "
                + String.join(", ", matchingMonths));

        scanner.close();
    }

    private static String getClothingAdvice(Season season) {
        return switch (season) {
            case WINTER -> "наденьте тёплую куртку";
            case SPRING -> "наденьте лёгкую куртку или ветровку";
            case SUMMER -> "наденьте футболку и лёгкие шорты или брюки";
            case AUTUMN -> "наденьте плащ или куртку и возьмите зонт";
        };
    }

    private static String formatDays(int days) {
        int mod100 = days % 100;
        if (mod100 >= 11 && mod100 <= 14) {
            return days + " дней";
        }
        return switch (days % 10) {
            case 1 -> days + " день";
            case 2, 3, 4 -> days + " дня";
            default -> days + " дней";
        };
    }

    private static String formatSeasonMonthsLabel(Season season) {
        return switch (season) {
            case WINTER -> "Зимние месяцы";
            case SPRING -> "Весенние месяцы";
            case SUMMER -> "Летние месяцы";
            case AUTUMN -> "Осенние месяцы";
        };
    }
}