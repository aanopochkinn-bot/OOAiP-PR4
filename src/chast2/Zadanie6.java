package chast2;

// ПР4, часть 2, задание 6.
//
// Шаг 1–2. Без try-catch вызов с null падает, и в стеке видно ДВА метода:
//   java.lang.NullPointerException: null key in getDetails
//       at ThrowsDemo.getDetails(...)
//       at ThrowsDemo.printMessage(...)
//   Исключение «всплывает» из getDetails в printMessage, а оттуда – дальше вверх.
// Шаг 3. Ставим try-catch в printMessage – тот, кто вызывает, решает, как обработать ошибку.
//   Программа не «ломается», а печатает понятное сообщение.
public class Zadanie6 {

    public void printMessage(String key) {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (NullPointerException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        Zadanie6 demo = new Zadanie6();
        demo.printMessage("abc");     // нормальный ключ
        demo.printMessage(null);      // ключ null – исключение поймано
        System.out.println("Программа продолжает работать");
    }
}
