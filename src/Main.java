//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Задание 1
        int firstFriday = 3;
        for (int i = 1; i <= 31; i++) {
            if (i == firstFriday) {
                System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчет");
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
    }
}