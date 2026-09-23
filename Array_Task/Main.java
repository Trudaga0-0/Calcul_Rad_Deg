package Array_Task;

// Массивы
// sqrt( abs( a1+a2...+an ))

import java.util.Random;// для создания случайных чисел
import java.util.Scanner;// сканер для ввода с клавиатуры

public class Main {
    public static void main(String[] args){

        //Scanner - тип данных; in - имя переменной; new - выделение памяти; System.in - смотрим ввод с клавиатуры
        Scanner in = new Scanner(System.in);
        System.out.printf("\nВведите размер массива: ");
        int N = in.nextInt();

        //Создаём массив
        double[] arr = Calcul_Array.create_array(N);

        // Заносим в переменную результат вычислений через функцию
        double result = Calcul_Array.sum_array(arr);

        // Цикл для вывода массива
        for (double a : arr)
            System.out.printf("%.2f ", a);

        // Выводим результат
        System.out.printf("\nОтвет: %.2f",result);
    }
}
