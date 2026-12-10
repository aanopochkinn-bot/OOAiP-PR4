package chast2;

import java.util.Scanner;

// ПР4, часть 2, задание 4: добавить блок finally к решению задания 2.
//
// [FINALLY] выполняется ВСЕГДА: и когда ошибки не было, и когда исключение поймано.
// Поэтому «Работа метода завершена» печатается при любом вводе (1, 0, Qwerty…).
// Обычно в finally закрывают ресурсы – файлы, соединения, сканеры.
public class Zadanie4 {

    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter an integer ");
        try {
            int i = Integer.parseInt(myScanner.next());
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Это не целое число");
        } catch (ArithmeticException e) {
            System.out.println("На ноль делить нельзя");
        } finally {
            System.out.println("Работа метода завершена (finally)");
        }
    }

    public static void main(String[] args) {
        new Zadanie4().exceptionDemo();
    }
}
