package chast2;

// ПР4, часть 2, задание 5: генерация своего исключения.
//
// Шаг 1. getDetails(null) выбрасывает NullPointerException с нашим сообщением «null key in getDetails».
//        [THROW] throw new ... – так МЫ сами создаём и бросаем исключение, когда видим ошибку.
// Шаг 2. Ловим исключение try-catch прямо внутри метода.
// [ОТВЕТ] Подходит ли это? Не очень: метод сам не знает, что делать с неправильным ключом –
//        это знает тот, кто его вызвал. Лучше пусть исключение уходит наверх к вызывающему коду.
public class Zadanie5 {

    public void getDetails(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");   // [THROW]
            }
            System.out.println("data for " + key);
        } catch (NullPointerException e) {
            System.out.println("Поймали: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Zadanie5 demo = new Zadanie5();
        demo.getDetails("abc");
        demo.getDetails(null);
    }
}
