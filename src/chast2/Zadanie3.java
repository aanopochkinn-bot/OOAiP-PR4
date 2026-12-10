package chast2;

import java.util.Scanner;

// ПР4, часть 2, задание 3: добавить catch (Exception e) В НАЧАЛО списка catch.
//
// [ОШИБКА КОМПИЛЯЦИИ] если поставить catch (Exception e) первым:
//     catch (Exception e) { ... }
//     catch (NumberFormatException e) { ... }   // error: exception NumberFormatException has already been caught
//   Exception – родитель всех этих исключений, он «ловит» их раньше, и нижние catch никогда не сработают.
//   Java считает такой недостижимый код ошибкой.
// [ИСПРАВЛЕНИЕ] catch идут от частного к общему: сначала наследники, Exception – последним.
//   Тогда общий catch ловит всё, что не поймали конкретные (например, ввод закончился).
public class Zadanie3 {

    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter an integer ");
        try {
            String intString = myScanner.next();
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Это не целое число");
        } catch (ArithmeticException e) {
            System.out.println("На ноль делить нельзя");
        } catch (Exception e) {                       // [ОБЩИЙ CATCH] – последним
            System.out.println("Другая ошибка: " + e);
        }
    }

    public static void main(String[] args) {
        new Zadanie3().exceptionDemo();
    }
}
