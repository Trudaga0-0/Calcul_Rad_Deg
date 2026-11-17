package Class_Task_Cone;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;// сканер для ввода с клавиатуры

public class Main {
    public static void main(String[] args) {

        /// Ссылочный тип данных
//        // c2 - ссылка на объект (объекта пока нет)
//        Cone c2;
//        // c3 - ссылка на объект (объекта пока нет)
//        Cone c3 = null;
//
//        // Создаём объект (new), инициализируем объект ( Cone() )
//        с2 = new Cone();
//        с3 = new Cone(100,10);

        try{
            Cone c1 = new Cone(100,10);

            /// Не знаем точное кол-во элементов и, если необходимо с ними работать, то используем ArrayList
            // Объявление массива размера 0
            // Не используются индексы, используем методы
            // Хранит только ссылочный тип данных
            ArrayList<Cone> boxes3 = new ArrayList<Cone>();
            Random random = new Random();

            //Цикл в котором в массив добавляются(add) случайные числа, проходя через сеттеры
            //Вывод радиусов и высот, которые хранятся в массиве
            for (int i = 0; i < 5; i++) {

                // Радиус
                System.out.printf("\n %d)", i+1);
                double radius = random.nextDouble() * 10 + 1;
                c1.set_radius(radius);
                System.out.printf("РАДИУС: %.4f\n", radius);

                // Высота
                double height = random.nextDouble() * 10 + 1;
                c1.set_height(height);
                System.out.printf("   ВЫСОТА: %.4f\n", height);

                Cone tmp = new Cone(c1.get_height(),c1.get_radius());
                boxes3.add(tmp);
            }

            System.out.println("\n\n");

            //Вывод всех результатов, применяя все элементы перебирая их до конца массива (boxes3.size() - размер массива)
            for (int i = 0; i < boxes3.size(); i++){
                double radius = boxes3.get(i).get_radius();
                double height = boxes3.get(i).get_height();

                System.out.printf("\n %d)", i+1);
                System.out.printf("Площадь основания конуса: %.4f\n",c1.S_base(radius));
                System.out.printf("   Площадь боковой поверхности конуса: %.4f\n",c1.S_side(height, radius));
                System.out.printf("   Объём конуса: %.4f\n",c1.Volum(height, radius));
                System.out.printf("   Площадь поверхности конуса: %.4f\n", c1.S_base(radius) + c1.S_side(height, radius) );
            }


            //System.out.println(c1.toString());
        }catch (IllegalArgumentException e){
            System.out.println(e.toString());
        }

        /// Использовать если элементы не будут добавляться и убираться
//        //Массив из 5 ссылок на объект. Объектов пока нет
//        Cone[] boxes = new Cone[5];
//        for (int i = 0; i < 5; i++){
//            //Создание и инициализация объекта
//            boxes[i] = new Cone();
//        }

    }
}

//      Cone c2 = new Cone();
//c2 - переменная
//c2 - переменная, тип которой является классом - объект
//c2 - объект = экземпляр класса