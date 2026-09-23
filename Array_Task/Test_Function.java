package Array_Task;

public class Test_Function{
    //Функция для теста
    //На вход идет args(аргумент)
    public static void Test(String[] args) {

        //Массив для проверки
        double[] arr1 = {1, 2, 3};

        double expected = Math.sqrt(6);//Переменная для сравнения ответов
        double actual = Calcul_Array.sum_array(arr1); // Переменная с вычислением через функцию

        // Проверка
        if (Math.abs(expected - actual) < 0.000001) {
            System.out.println("Тест пройден");
        } else {
            System.out.println("Тест провален");
            System.out.println("Ожидалось: " + expected);
            System.out.println("Получено:  " + actual);
        }
    }
}