package chast1;

import java.util.Scanner;

// ПР4, часть 1, задание 2: «От 1 до n». Вывести числа 1 2 3 ... n.
public class Zadanie2 {

    static void print(int n) {
        if (n == 0) {          // БАЗОВЫЙ СЛУЧАЙ
            return;
        }
        print(n - 1);          // ШАГ: сначала выводим 1 ... n-1
        System.out.print(n + " ");   // потом само n
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("n = ");
        print(sc.nextInt());
    }
}
