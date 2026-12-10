package chast2;

import java.util.Scanner;

// ПР4, часть 2, задание 8:
//   1) у getKey нет throws Exception;
//   2) getKey сам обрабатывает исключение в try-catch;
//   3) [ЦИКЛ] если ключ неправильный (пустой), пользователь вводит его ещё раз.
// Цикл while(true) завершается командой break, когда ключ обработан без ошибки.
public class Zadanie8 {
    private final Scanner myScanner = new Scanner(System.in);

    public void getKey() {
        while (true) {
            System.out.print("Введите ключ (пустая строка – ошибка): ");
            String key = myScanner.nextLine();
            try {
                printDetails(key);
                break;                                 // всё хорошо – выходим из цикла
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Попробуйте ещё раз.");
            }
        }
    }

    public void printDetails(String key) throws Exception {
        System.out.println(getDetails(key));
    }

    private String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        new Zadanie8().getKey();
    }
}
