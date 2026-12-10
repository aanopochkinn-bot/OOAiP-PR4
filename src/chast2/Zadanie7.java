package chast2;

import java.util.Scanner;

// ПР4, часть 2, задание 7: исключение проходит через цепочку вызовов getKey -> printDetails -> getDetails.
//
// [ОШИБКА КОМПИЛЯЦИИ] в исходном коде: unreported exception java.lang.Exception;
//   must be caught or declared to be thrown.
//   Exception – ПРОВЕРЯЕМОЕ исключение (checked). Java требует: его либо ловят (catch),
//   либо объявляют в заголовке метода (throws). В printDetails стоит throw e внутри catch –
//   исключение выбрасывается снова, но метод не объявил throws Exception.
//   (В getDetails та же проблема: throw new Exception без throws.)
// [ИСПРАВЛЕНИЕ] способ 2 из методички: убираем лишние try-catch, ставим throws у методов,
//   которые сами не обрабатывают ошибку, и ловим её в одном месте – в getKey.
// Ещё одна ошибка исходника: key == "" сравнивает ССЫЛКИ строк. Правильно – key.isEmpty() / equals.
public class Zadanie7 {

    public void getKey() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Введите ключ: ");
        String key = myScanner.nextLine();
        try {
            printDetails(key);
        } catch (Exception e) {                      // ловим в одном месте
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    public void printDetails(String key) throws Exception {       // [THROWS] пробрасываем выше
        String message = getDetails(key);
        System.out.println(message);
    }

    private String getDetails(String key) throws Exception {      // [THROWS]
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        new Zadanie7().getKey();
    }
}
