//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Задание 1
        // Дата первой пятницы месяца (например, первая пятница выпадает на 3-е число)
        int firstFriday = 3;

        // Цикл по всем числам месяца от 1 до 31
        for(int day = 1; day <= 31; day++) {
            // Проверяем, является ли текущий день пятницей
            if(day >= firstFriday && (day - firstFriday) % 7 == 0) {
                // Форматируем сообщение с датой пятницы
                String message = String.format(
                        "Сегодня пятница, %d-е число. Необходимо подготовить отчет.",
                        day
                );
                System.out.println(message);
            }
        }

        // Задание 2
        int completedDistance = 0;
        do {
            System.out.println("Держитесь! Осталось " + completedDistance + " метров");
            completedDistance += 500;
        } while (completedDistance <= 42_195);
        System.out.println("");

        for (int i = 0; i <= 42_195; i+=500) {
            System.out.println("Держитесь! Осталось " + i + " метров");
        }

        // Задание 3
        int counterDays = 0;
        int currentDay = 1;
        int remainingAmount = 2000;
        while (remainingAmount >= 0) {
            if (currentDay % 5 != 0) {
                remainingAmount -= 100;
                currentDay += 1;
                counterDays += 1;
            } else {
                currentDay += 1;
                counterDays += 1;
                continue;
            }
        }
        System.out.println("Суммы хватает на " + (counterDays-1) + " дней парковки.");

        int budget = 2000;
        int daysCount = 0;
        for (int Day = 1; budget >= 0; Day++, daysCount++) {
            if (Day % 5 == 0) {
                continue;
            }
            budget -= 100;
        }

        daysCount--;

        System.out.println("Суммы хватает на " + daysCount + " дней парковки.");

        // Задание 4
        int month = 0;
        double total = 0.0;

        while (true) {
            total += 15_000.0;

            if ((month != 0) && (month % 6 == 0)) {
                total *= 1.07;
            }

            System.out.printf("%d-й месяц: %.2f руб.%n", month+1, total);

            if (total >= 12_000_000.0) {
                break;
            }
            month++;
        }

        // Задание 5
        int charge = 20;
        int minute = 0;
        int overheats = 0;

        while (charge < 100 && overheats <= 3) {
            minute++;
            if (minute % 10 == 0) {
                System.out.println("Перегрев устройства на минуте " + minute);
                overheats++;
                if (overheats > 3) {
                    break;
                }
                minute += 2;
                continue;
            }
            charge += 2;
        }
        if (overheats > 3) {
            System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
        } else {
            System.out.println("Аккумулятор полностью заряжен.");
        }
        // Итоговая статистика
        System.out.println("Время зарядки составило " + minute + " минут.");
    }
}