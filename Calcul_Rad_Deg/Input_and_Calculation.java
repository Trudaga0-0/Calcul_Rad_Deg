package Calcul_Rad_Deg;

import java.util.Scanner;


public class Input_and_Calculation {
    //Scanner - тип данных; in - имя переменной; new - выделение памяти; System.in - смотрим ввод с клавиатуры
    static Scanner in = new Scanner(System.in);

    //Можно использовать ввода в главной программе вместо этой функции
    //Метод для ввода радиуса и сохранения в переменную
    public static double radius(){
        System.out.printf("\nВведите радиус сектора: ");
        double Radius = in.nextDouble();

        return Radius;
    }

    //Можно использовать ввода в главной программе вместо этой функции
    //Метод для ввода +/-
    public static char PlusOrMinus(){
        // Просим выбрать с помощью чего будем считать площадь
        System.out.printf("\nЕсли ввод будет в градусах +, если в радианах - : ");
        char Choice = in.next().charAt(0); // next - берёт значение после ввода; chartAt(0) - берёт первый символ

        return Choice;
    }

    //Можно использовать ввода в главной программе вместо этой функции
    //Метод для ввода градусов
    public static double degree(){
        // Просим ввести градусы
        System.out.printf("\nВведите градусы: ");
        double Degrees = in.nextDouble();

        return Degrees;
    }

    //Метод для получения результата площади сектора с помощью формулы S = (Rad*Radius^2)/2
    // Rad - радианы; Radius - радиус
    public static double Result(double Rad, double Radius){
        double result = (Rad * Radius*Radius)/2.0;
        return result;
    }

    //Можно использовать ввода в главной программе вместо этой функции
    //Метод для ввода радиан
    public static double rad(){
        // Просим ввести радианы
        System.out.printf("\nВведите радианы: ");
        double Rad = in.nextDouble();

        return Rad;
    }

}
