public class Main11 {

    public static void main(String[] args) {

        Card card = new Card("123456789", "1234", 2000);

        Atm atm = new Atm(card);

        try {
            atm.checkPin("1111");

        } catch (WrongPinException e) {
            System.out.println(e.getMessage());

        } catch (CardBlockedException e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println("Сеанс завершён");
        }


        try {
            atm.withdraw("500");

        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка: " + e.getMessage());

        } catch (InvalidAmountException e) {
            System.out.println("Ошибка суммы: " + e.getMessage());

        } finally {
            System.out.println("Сеанс завершён");
        }



        try {
            atm.withdraw("2000");

        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка: " + e.getMessage());

        } catch (InvalidAmountException e) {
            System.out.println("Ошибка суммы: " + e.getMessage());

        } finally {
            System.out.println("Сеанс завершён");
        }


        try {
            atm.withdraw("abc");

        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());

        } catch (InvalidAmountException e) {

            System.out.println("Ошибка суммы: " + e.getMessage());

            System.out.println(
                    "Причина: " + e.getCause().getClass().getSimpleName()
            );

        } finally {
            System.out.println("Сеанс завершён");
        }


        try {
            atm.checkPin("1111");

        } catch (WrongPinException | CardBlockedException e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println("Сеанс завершён");
        }

        try {
            atm.checkPin("1111");

        } catch (WrongPinException | CardBlockedException e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println("Сеанс завершён");
        }
    }
}