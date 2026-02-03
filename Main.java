//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.printf("задание 1");

        int firstFriday = 3;
        int totalMessages = 0;
        for (int day = 1; day <= 31; day++) {
            if ((day - firstFriday) % 7 == 0 && day >= firstFriday) {
                System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
                totalMessages++;
            }
        }
        if (totalMessages >= 4 && totalMessages <= 5) {
            System.out.println("Количество напоминаний в месяце: " + totalMessages);
        } else {
            System.out.println("Количество напоминаний: " + totalMessages + ". Проверьте правильность первого дня пятницы.");
        }

        System.out.printf("задание 2");

        int distance = 0;
        int totalDistance = 42195;
        int step = 500;
        do {
            distance += step;
            if (distance <= totalDistance) {
                int remaining = totalDistance - distance;
                System.out.println("Держитесь! Осталось " + remaining + " метров.");
            }
        } while (distance < totalDistance);

        int metre = 0;

        //for
        for (; metre < 42195; ) {
            int remaining = 42195 - metre;
            System.out.println("Держитесь! Осталось " + remaining + " метров.");
            metre += 500;
        }

        System.out.printf("задание 3");

        int days = 0;
        int budget = 1000;

        while (budget > 0) {
            days++;

            if (days % 7 == 5) {
                continue;
            }
            budget -= 100;
        }

        System.out.println("Бюджета хватит на " + days + " дней.");
//for
        int days1 = 0;
        int budget1 = 1000;

        for (; budget1 > 0; days1++) {
            if ((days1 + 1) % 7 == 5) {
                continue;
            }
            budget1 -= 100;
        }

        System.out.println("Бюджета хватит на " + days1 + " дней.");

        System.out.printf("задание 4");

        int month = 0;
        double total = 0;

        while (true) {
            month++;
            total += 15000;
            if (month % 6 == 0) {
                total += total * 0.07;
            }
            System.out.printf("Месяц %d: сумма накоплений = %.2f ₽\n", month, total);
            if (total >= 12000000) {
                break;
            }
        }

        System.out.println("Достигнута цель накоплений за " + month + " месяцев.");

        System.out.printf("задание 5");

        int charge = 20;
        int minute = 0;
        int overheats = 0;

        while (charge < 100 && overheats <= 3) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Произошел перегрев! Количество перегревов: " + overheats);
                minute += 2;
                continue;
            }
            charge += 2;
            if (charge > 100) {
                charge = 100;
            }
        }
        if (overheats > 3) {
            System.out.println("Зарядка завершена досрочно. Текущий заряд: " + charge + "%");
        }
        System.out.println("Общее время зарядки: " + minute + " минут");
        System.out.println("end");
    }
}

