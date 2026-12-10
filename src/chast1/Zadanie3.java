package chast1;

import java.util.Scanner;

// ПР4, часть 1, задание 3: «От A до B». Вывести все числа от A до B.
// Если A < B – по возрастанию, если A > B – по убыванию.
public class Zadanie3 {

    static void print(int a, int b) {
        System.out.print(a + " ");
        if (a == b) {              // БАЗОВЫЙ СЛУЧАЙ: дошли до B
            return;
        }
        if (a < b) {
            print(a + 1, b);       // ШАГ вверх
        } else {
            print(a - 1, b);       // ШАГ вниз
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("A = ");
        int a = sc.nextInt();
        System.out.print("B = ");
        int b = sc.nextInt();
        print(a, b);
    }
}
