package chast2;

import java.util.Scanner;

// ПР4, часть 2, задание 2: ввод числа и деление 2 / i.
//
// Шаг 2. Что будет при разном вводе (без try-catch):
//   Qwerty -> NumberFormatException: строку нельзя превратить в int
//   0      -> ArithmeticException: / by zero
//   1.2    -> NumberFormatException: дробное число не int
//   1      -> выведет 2, ошибок нет
// Шаг 3. Добавляем try и два catch – по одному на каждое исключение, программа больше не падает.
public class Zadanie2 {

    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter an integer ");
        String intString = myScanner.next();
        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (NumberFormatException e) {          // ввели не целое число
            System.out.println("Это не целое число: " + intString);
        } catch (ArithmeticException e) {            // ввели 0
            System.out.println("На ноль делить нельзя");
        }
    }

    public static void main(String[] args) {
        new Zadanie2().exceptionDemo();
    }
}
