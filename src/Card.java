public class Card {

    private String number;
    private String pin;
    private double balance;

    private int wrongAttempts;
    private boolean blocked;

    public Card(String number, String pin, double balance) {
        this.number = number;
        this.pin = pin;
        this.balance = balance;
    }

    public String getNumber() {
        return number;
    }

    public String getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public int getWrongAttempts() {
        return wrongAttempts;
    }

    public void incrementWrongAttempts() {
        wrongAttempts++;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void block() {
        blocked = true;
    }
}