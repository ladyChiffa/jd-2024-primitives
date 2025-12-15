import java.util.Scanner;

public class Main {

    public static int taxEarningsMinusSpendings(int earnings, int spendings) {
        int tax = (earnings - spendings) * 15 / 100;
        return tax >= 0 ? tax : 0;
    }
    public static int taxEarnings(int earnings) {
        int tax = earnings * 6 / 100;
        return tax >= 0 ? tax : 0;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Hello and welcome!");

        String oper;
        int earnings = 0;
        int spendings = 0;
        int money;
        String moneyStr;

        while (true) {
            System.out.println("");
            System.out.println("Выберите операцию и введите её номер:");
            System.out.println("1 - Добавить новый доход");
            System.out.println("2 - Добавить новый расход");
            System.out.println("3 - Получить рекомендацию по системе налогообложения");
            System.out.print  ("Введите номер операции: ");
            oper = scanner.nextLine();

            if (oper.equals("end")) {
                break;
            }

            int operation = Integer.parseInt(oper);
            switch (operation) {
                case 1:
                    System.out.print("Введите сумму дохода: ");
                    moneyStr = scanner.nextLine();
                    money = Integer.parseInt(moneyStr);
                    earnings += money;
                    break;
                case 2:
                    System.out.print("Введите сумму расхода: ");
                    moneyStr = scanner.nextLine();
                    money = Integer.parseInt(moneyStr);
                    spendings += money;
                    break;
                case 3:
                    int tax1 = taxEarningsMinusSpendings(earnings, spendings);
                    int tax2 = taxEarnings(earnings);

                    System.out.println("");
                    System.out.println("    ВЫБОР СИСТЕМЫ НАЛОГООБЛОЖЕНИЯ");
                    System.out.println("    Сумма ваших доходов:  " + earnings + " рублей");
                    System.out.println("    Сумма ваших расходов: " + spendings + " рублей");

                    if (tax1 > tax2) {
                        System.out.println("    Мы советуем вам УСН доходы");
                        System.out.println("    Ваш налог составит: " + tax2 + " рублей");
                        System.out.println("    Налог на другой системе: " + tax1 + " рублей");
                        System.out.println("    Экономия: " + (tax1 - tax2) + " рублей");
                    } else {
                        System.out.println("    Мы советуем вам УСН доходы минус расходы");
                        System.out.println("    Ваш налог составит: " + tax1 + " рублей");
                        System.out.println("    Налог на другой системе: " + tax2 + " рублей");
                        System.out.println("    Экономия: " + (tax2 - tax1) + " рублей");
                    }
                    break;
                default:
                    System.out.println("Такой операции нет");
            }
        }
        System.out.println("");
        System.out.println("Програма закончена");
        System.out.println("Благодарим за обращение к нашему калькулятору!");
    }
}