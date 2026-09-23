package Array_Task;

public class Help {

    //Метод для проверки аргументов
    //Запуск проходит через терминал и после вызова файла пишем -help/--help/-h
    //На вход принимаем args(аргументы)
    public static void help_one(String[] args){

        //Проверка, хочет ли пользователь получить помощь
        if (args.length > 0){
            if (args[0].equals("--help") || args[0].equals("-help") || args[0].equals("-h") ){
                System.out.println("Решение по формуле sqrt(abs(a1+a2...+an))");
                System.out.println("Автор: Гаврилов Владимир АПК-25");
                return;
            }

            // Если введено меньше 3 элементов
            if (args.length < 1){
                System.out.printf("Не верное кол-во введённых значений!");
                System.out.printf("Необходимо ввести Радиус,выбрать Градусы или Радиан и затем их значение !");

                //Аварийно завершаем программу; exit(1) - завершение программы
                System.exit(1);
            }

            //Проверка, на переизбыток аргументов
            if (args.length > 1) {
                System.out.println("Слишком много аргументов!");
                System.out.println( "Необходимо ввести только 1 аргумент: Размер массива" );
                System.exit(1);
            }

            int K = Integer.parseInt(args[0]);
            //Создаём массив
            double[] arr = Calcul_Array.create_array(K);

            // Заносим в переменную результат вычислений через функцию
            double result = Calcul_Array.sum_array(arr);


        }
    }
}
