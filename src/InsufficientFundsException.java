public class InsufficientFundsException extends Exception {

    private double missingAmount;

    public InsufficientFundsException(double missingAmount) {
        super("Недостаточно средств, не хватает " + missingAmount);

        this.missingAmount = missingAmount;
    }

    public double getMissingAmount() {
        return missingAmount;
    }
}