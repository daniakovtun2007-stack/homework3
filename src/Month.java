public enum Month {
    JANUARY("Январь", 31, Season.WINTER),
    FEBRUARY("Февраль", 28, Season.WINTER),
    MARCH("Март", 31, Season.SPRING),
    APRIL("Апрель", 30, Season.SPRING),
    MAY("Май", 31, Season.SPRING),
    JUNE("Июнь", 30, Season.SUMMER),
    JULY("Июль", 31, Season.SUMMER),
    AUGUST("Август", 31, Season.SUMMER),
    SEPTEMBER("Сентябрь", 30, Season.AUTUMN),
    OCTOBER("Октябрь", 31, Season.AUTUMN),
    NOVEMBER("Ноябрь", 30, Season.AUTUMN),
    DECEMBER("Декабрь", 31, Season.WINTER);

    private final String russianName;
    private final int days;
    private final Season season;

    Month(String russianName, int days, Season season) {
        this.russianName = russianName;
        this.days = days;
        this.season = season;
    }

    public String getRussianName() {
        return russianName;
    }

    public int getDays() {
        return days;
    }

    public Season getSeason() {
        return season;
    }

    public Month next() {
        Month[] months = values();
        return months[(this.ordinal() + 1) % months.length];
    }

    public static Month fromNumber(int number) {
        if (number < 1 || number > 12) {
            throw new IllegalArgumentException("Номер месяца должен быть от 1 до 12, получено: " + number);
        }
        return values()[number - 1];
    }
}