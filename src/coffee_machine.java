package coffee_machine;
import java.util.Scanner;

public class coffee_machine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите сумму: ");
        int moneyAmount = scanner.nextInt();

        int cappucinoPrice = 180;
        int lattePrice = 160;
        int americanoPrice = 140;
        int espressoPrice = 120;
        int waterPrice = 100;

        boolean isMilkEnough = true;

        boolean moneyEnoughForCappucino = moneyAmount >= cappucinoPrice && isMilkEnough;
        boolean moneyEnoughForLatte = moneyAmount >= lattePrice && isMilkEnough;
        boolean moneyEnoughForAmericano = moneyAmount >= americanoPrice;
        boolean moneyEnoughForEspresso = moneyAmount >= espressoPrice;
        boolean moneyEnoughForWater = moneyAmount >= waterPrice;

        boolean canBuyAnything =
                moneyEnoughForCappucino ||
                        moneyEnoughForLatte ||
                        moneyEnoughForAmericano ||
                        moneyEnoughForEspresso ||
                        moneyEnoughForWater;


        if (canBuyAnything) {
            System.out.println("Доступные напитки: ");

        if (moneyEnoughForCappucino)
            System.out.println("1 - Капучино :)");

        if (moneyEnoughForLatte)
            System.out.println("2 - Латте :)");

        if (moneyAmount >= americanoPrice)
            System.out.println("3 - Американо :)");

        if (moneyAmount >= espressoPrice)
            System.out.println("4 - Эспрессо :)");

        if (moneyAmount >= waterPrice)
            System.out.println("5 - Водичка :)");

        boolean validChoice = false;
        while (!validChoice) {
            System.out.println("Выберите напиток: ");
            int choice = scanner.nextInt();


            switch (choice) {
                case 1:
                    if (moneyEnoughForCappucino) {
                        System.out.println("Вы выбрали капучино");
                        validChoice = true;
                    } else {
                        System.out.println("Некорректный выбор");
                    }
                    break;

                case 2:
                    if (moneyEnoughForLatte) {
                        System.out.println("Вы выбрали латте");
                        validChoice = true;
                    } else {
                        System.out.println("Некорректный выбор");
                    }
                    break;

                case 3:
                    if (moneyEnoughForAmericano) {
                        System.out.println("Вы выбрали американо");
                        validChoice = true;
                    } else {
                        System.out.println("Некорректный выбор");
                    }
                    break;

                case 4:
                    if (moneyEnoughForEspresso) {
                        System.out.println("Вы выбрали эспрессо");
                        validChoice = true;
                    } else {
                        System.out.println("Некорректный выбор");
                    }
                    break;

                case 5:
                    if (moneyEnoughForWater) {
                        System.out.println("Вы выбрали воду");
                        validChoice = true;
                    } else {
                        System.out.println("Некорректный выбор");
                    }
                    break;

                default:
                    System.out.println("Некорректный выбор");
                }
            }
        } else {
            System.out.println("Недостаточно средств :( Пополните счет");
        }
        scanner.close();

    }

}
