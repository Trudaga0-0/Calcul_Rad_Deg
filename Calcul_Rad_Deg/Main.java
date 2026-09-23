package Calcul_Rad_Deg;

//Найти площадь сектора, радиус которого равен 13.7, а дуга содержит заданное число радиан φ.

public class Main {
    public static void main(String[] args){
        double result = 0.0;

        //Для проверки аргументов
        //На вход принимаем аргумент
        Help.help_one(args);

        // Просим ввести радиус сектора
        double Radius = Input_and_Calculation.radius();
        //Метод для проверки Радиуса
        //На вход принимаем Радиус
        AutoTest.TestRadius(Radius);

        // Просим выбрать с помощью чего будем считать площадь
        char Choice = Input_and_Calculation.PlusOrMinus();
        //Метод для проверки Выбора +/-
        //На вход принимаем +/-
        AutoTest.TestPlusOrMinus(Choice);

        //Выводим итоговый результат
        //Принимаем в метод .choice +/-, радиус и переменную где будет храниться результат
        System.out.printf("\nПлощадь сектора => %.2f", Choice_D_R.choice(Choice,Radius,result));
    }
}
