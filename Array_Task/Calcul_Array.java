package Array_Task;

import java.lang.Math;
import java.util.Random;

public class Calcul_Array {

    // Функция для создания массива со случайными числами
    // На вход принимаем целое число для размера массива
    public static double[] create_array(int N){
        double[] arr = new double[N];
        Random rnd = new Random(); //Random() - начальное значение для генерации слуйчаных чисел

        for(int i = 0; i<arr.length; i++){
            arr[i] = rnd.nextDouble(-100.00, 100.00);
        }
        return arr;
    }

    //Функция для подсчета суммы модулей чисел
    // На вход принимаем массив с числами
    public static double sum_array(double[] arr){

        // Переменная для сохранения результата суммы
        double sum = 0.0;

        // Перебираем массив arr поэлементно(el)
        for (double el : arr)

            //Считаем сумму модулей массива
            sum += Math.abs(el);

        // Берём корень от суммы
        sum = Math.sqrt(sum);
        return sum;
    }
}
