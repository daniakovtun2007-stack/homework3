public class Atm {

    private Card card;

    public Atm(Card card) {
        this.card = card;
    }

    public void checkPin(String enteredPin)
            throws WrongPinException, CardBlockedException {

        if (card.isBlocked()) {
            throw new CardBlockedException("Карта заблокирована");
        }

        if (!card.getPin().equals(enteredPin)) {

            card.incrementWrongAttempts();

            if (card.getWrongAttempts() >= 3) {
                card.block();

                throw new CardBlockedException(
                        "Карта заблокирована после трех неправильных PIN"
                );
            }

            throw new WrongPinException(
                    "Неверный PIN. Осталось попыток: "
                            + (3 - card.getWrongAttempts())
            );
        }
    }

    public void withdraw(String amountText)
            throws InsufficientFundsException {

        double amount;

        try {
            amount = Double.parseDouble(amountText);

        } catch (NumberFormatException e) {

            throw new InvalidAmountException(
                    "\"" + amountText + "\" не является числом",
                    e
            );
        }

        if (amount <= 0 || amount % 100 != 0) {
            throw new InvalidAmountException(
                    "Сумма должна быть положительной и кратной 100"
            );
        }

        if (amount > card.getBalance()) {

            double missingAmount = amount - card.getBalance();

            throw new InsufficientFundsException(missingAmount);
        }

        card.setBalance(card.getBalance() - amount);

        System.out.println(
                "Выдано: " + amount
                        + ". Остаток: " + card.getBalance()
        );
    }

    public Card getCard() {
        return card;
    }
}