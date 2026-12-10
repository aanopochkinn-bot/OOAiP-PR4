package chast2;

// ПР4, часть 2, задание 1: деление на ноль.
//
// Шаг 1. System.out.println(2 / 0) – программа падает:
//        java.lang.ArithmeticException: / by zero
//        Целые числа на ноль делить нельзя, JVM сама выбрасывает исключение.
// Шаг 2. 2.0 / 0.0 – ошибки НЕТ, печатается Infinity: у дробных чисел (double) есть
//        специальные значения бесконечность и NaN, поэтому исключения не возникает.
//        Затем оборачиваем деление в try-catch.
// Шаг 3. Теперь вместо падения печатается «Attempted division by zero» – исключение перехвачено,
//        программа продолжает работать.
public class Zadanie1 {

    public void exceptionDemo() {
        System.out.println(2.0 / 0.0);                      // Шаг 2: Infinity
        try {                                               // [TRY] код, где может быть ошибка
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {                   // [CATCH] что делаем при ошибке
            System.out.println("Attempted division by zero");
        }
    }

    public static void main(String[] args) {
        new Zadanie1().exceptionDemo();
        System.out.println("Программа не упала и дошла до конца");
    }
}
