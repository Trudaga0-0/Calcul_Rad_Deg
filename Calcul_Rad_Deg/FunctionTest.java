package Calcul_Rad_Deg;

//javac -d out *.java
//java -ea -cp out Calcul_Rad_Deg.FunctionTest
public class FunctionTest {

    //Функция итогов проверки
    public static void main(String[] args) {
        System.out.println("ТЕСТЫ");

        testResult();
        testRadius();
        testDegree();
        testRad();
        testPlusOrMinus();

        System.out.println("ВСЁ В НОРМЕ");
    }


    //Проверяем функцию Result.
    //Формула: S = Rad * Radius^2 / 2
    static void testResult() {
        double result = Input_and_Calculation.Result(Math.PI, 2);

        // pi * 2^2 / 2 = 2*pi
        assert Math.abs(result - 2 * Math.PI) < 0.000001 :"Ошибка Result(): ожидалось " + (2 * Math.PI) + ", получено " + result;

        result = Input_and_Calculation.Result(2, 3);

        // 2 * 3^2 / 2 = 9
        assert Math.abs(result - 9.0) < 0.000001 :"Ошибка Result(): ожидалось 9.0, получено " + result;

        System.out.println("testResult() +");
    }

    //Проверяем допустимые значения радиуса.
    static void testRadius() {
        AutoTest.TestRadius(1);
        AutoTest.TestRadius(13.7);
        AutoTest.TestRadius(100);

        System.out.println("testRadius() +");
    }

    //Проверяем допустимые значения градусов
    static void testDegree() {
        AutoTest.TestDegree(0);
        AutoTest.TestDegree(90);
        AutoTest.TestDegree(360);

        System.out.println("testDegree() +");
    }

    //Проверяем допустимые значения радиан
    static void testRad() {
        AutoTest.TestRad(0);
        AutoTest.TestRad(Math.PI);
        AutoTest.TestRad(2 * Math.PI);

        System.out.println("testRad() +");
    }

    //Проверяем допустимые варианты выбора
    static void testPlusOrMinus() {
        AutoTest.TestPlusOrMinus('+');
        AutoTest.TestPlusOrMinus('-');

        System.out.println("testPlusOrMinus() +");
    }
}
