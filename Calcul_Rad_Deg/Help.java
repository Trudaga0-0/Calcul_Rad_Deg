package Calcul_Rad_Deg;

public class Help {

    //Метод для проверки аргументов
    //Запуск проходит через терминал и после вызова файла пишем -help/--help/-h
    //На вход принимаем args(аргументы)
    public static void help_one(String[] args){

        //Проверка, хочет ли пользователь получить помощь
        if (args.length > 0){
            if (args[0].equals("--help") || args[0].equals("-help") || args[0].equals("-h") ){
                System.out.println("\nПлощадь считается через формулу: S = (a*r^2)/2 \n a - радианы; r - радиуc;\n");
                System.out.println("Формула для перевода градусов в радианы: d*(pi/180) \n d - градусы; pi - число пи(3.141592...)\n");
                return;
            }

            // Если введено меньше 3 элементов
            if (args.length < 3){
                System.out.printf("Не верное кол-во введённых значений!");
                System.out.printf("Необходимо ввести Радиус,выбрать Градусы или Радиан и затем их значение !");

                //Аварийно завершаем программу; exit(1) - завершение программы
                System.exit(1);
            }

            //Проверка, на переизбыток аргументов
            if (args.length > 3) {
                System.out.println("Слишком много аргументов!");
                System.out.println( "Необходимо ввести только 3 аргумента: радиус, +/- и значение." );
                System.exit(1);
            }

            //Получаем радиус
            double Radius = Double.parseDouble(args[0]);

            //Получаем выбор +/-
            char Choice = args[1].charAt(0);

            //Получаем градусы или радианы
            double Value = Double.parseDouble(args[2]);

            //Выводим полученные значения
            System.out.println("\nАргументы:");
            System.out.println("Радиус: " + Radius);
            System.out.println("Выбор: " + Choice);
            System.out.println("Значение: " + Value);
        }
    }
}
