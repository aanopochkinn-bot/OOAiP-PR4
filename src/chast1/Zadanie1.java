package chast1;

import java.util.Scanner;

// ПР4, часть 1, задание 1: «Треугольная последовательность».
// Последовательность 1 2 2 3 3 3 4 4 4 4 ... (число k повторяется k раз).
// По данному n вывести первые n членов. Пример: n = 5 -> 1 2 2 3 3
public class Zadanie1 {

    // n    – сколько чисел ещё надо вывести
    // k    – какое число сейчас печатаем
    // left – сколько раз его ещё осталось напечатать
    static void print(int n, int k, int left) {
        if (n == 0) {                    // БАЗОВЫЙ СЛУЧАЙ: всё вывели – стоп
            return;
        }
        System.out.print(k + " ");
        if (left > 1) {
            print(n - 1, k, left - 1);   // ШАГ: то же число ещё раз
        } else {
            print(n - 1, k + 1, k + 1);  // ШАГ: следующее число, оно повторится k+1 раз
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("n = ");
        int n = sc.nextInt();
        print(n, 1, 1);                  // начинаем с 1, она повторяется 1 раз
    }
}
