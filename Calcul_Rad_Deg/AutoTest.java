package Calcul_Rad_Deg;

import java.util.Scanner;
//Для запуска автотеста нужно ввести папку целиком с программой и перед ними поставить -ea

public class AutoTest {

    //Метод для проверки радиуса
    //На вход принимаем  Радиус
    static void TestRadius(double Radius){
        assert Radius > 0 : "Введено неверное значение Радиус должен быть > 0, Ввели : " + Radius;
    }

    //Метод для проверки выбора
    //На вход принимаем +/-
    static void TestPlusOrMinus(char Choice){
        assert (Choice == '+' || Choice == '-'): "Введен неверный символ, нужно + или -, Ввели : " + Choice;
    }

    //Метод для проверки градусов
    //На вход принимаем градусы
    static void TestDegree(double Degrees){
        assert (Degrees >=0 ): "Нужно градусы от 0, Введено: " + Degrees;
    }

    //Метод для проверки радиан
    //На вход принимаем радианы
    static void TestRad(double Rad){
        assert (Rad >=0 ): "Нужно радианы от 0, Введено: " + Rad;
    }

    //Метод для проверки результата
    //На вход принимаем результат вычислений
    static void TestResult(double result){
        assert result == 0.0: "Ответ: " + result + " Соответственно введены неправильные данные";
    }

    //Метод для парсинга и вывода ошибок
    //Принимаем Radius(Радиус),Choice( +/- ),args (аргумент)
    public static void Parsing(double Radius, char Choice, String[] args){

        //try - участок код, который может привести к ошибке,
        //catch - нужен для вывода ошибки ( е - помогает сохранить причину ошибки)
        try {
            Radius = Double.parseDouble(args[0]);
            Choice = args[1].charAt(0);
        }
        //NumberFormatException - ошибка формата
        catch (NumberFormatException e) {
            System.err.println("Радиус должен быть числом: " + args[0]);

            System.exit(1);
        }
        //ArrayIndexOutOfBoundsException - ошибка ввода кол-ва аргументов
        catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Нужно передать 2 аргумента: радиус и выбор +/-");

            System.exit(1);
        }
        //StringIndexOutOfBoundsException - ошибка ввода(второй аргумент пустой)
        catch (StringIndexOutOfBoundsException e) {
            System.err.println("Второй аргумент не должен быть пустым");

            System.exit(1);
        }
    }

}
