package Heir_Quadcopter;

/// Главный класс программы
public class Main {
    public static void main(String[] args) {

        /// Создание обычного дрона
        Copter co = new Copter(500, 70, "Mobula 7");
        System.out.println("Обычный коптер:");
        System.out.println(co);

        /// Создание гоночного дрона
        Racing_copter r1 = new Racing_copter(400, 30, "Mobula 7", true, 3.5);
        // Изменение ускорения
        r1.set_acceleration(10);
        // Вывод информации о гоночном дроне
        System.out.println("\nГоночный коптер:");
        System.out.println(r1);

        /// Создание грузового дрона
        Cargo_copter ca1 = new Cargo_copter();
        // Установка максимальной грузоподъёмности
        ca1.set_max_payload(5);
        // Загрузка груза весом 2 кг
        ca1.load_cargo(2);
        // Загрузка дополнительного груза весом 3 кг
        ca1.load_cargo(3);
        // Вывод информации о грузовом дроне
        System.out.println("\nГрузовой коптер:");
        System.out.println(ca1);
        // Полная разгрузка дрона
        ca1.drop_cargo();
        // Вывод текущего веса груза
        System.out.println("Вес после разгрузки: " + ca1.get_current_payload());

        /// Создание дрона для съёмки
        Cinema_copter ci1 = new Cinema_copter();
        // Установка разрешения камеры
        ci1.set_camera_resolution("4K");
        System.out.println("\nКоптер для съёмки:");
        // Начало записи видео
        ci1.start_recording();
        // Вывод информации о дроне для съёмки
        System.out.println(ci1);
        // Остановка записи видео
        ci1.stop_recording();


        /// Применение методов
        System.out.println("\nПолёты:");
        r1.enable_turbo();
        r1.take_off();
        r1.fly(100);
        r1.land();

        ca1.load_cargo(2);
        ca1.take_off();
        ca1.fly(200);
        ca1.drop_cargo();
        ca1.land();

        ci1.take_off();
        ci1.take_photo();
        ci1.fly(150);
        ci1.land();

        /// Демонстрация динамического полиморфизма
        /// Динамический полиморфизм - этоо выбор реализации метода во время выполнения программы в зависимости от типа объекта.
        System.out.println("\nДинамический полиморфизм:");

        /// Создание ссылок базового класса на объекты производных классов
        Copter p1 = new Racing_copter();
        Copter p2 = new Cargo_copter();
        Copter p3 = new Cinema_copter();

        /// Вызов переопределённых виртуальных методов
        // Вызывается метод toString() производного класса
        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());

        /// Методы fly и get_battery_consumption выбираются по типу объекта
        Copter[] copters = {p1, p2, p3};
        for (Copter p : copters) {
            p.take_off();
            p.fly(100);
            p.land();
            System.out.println("Расход на метр: " + p.get_battery_consumption());
        }

        /// Вызов доступных методов базового класса
        System.out.println("Батарея: " + p1.get_battery());
        System.out.println("Максимальная скорость: " + p1.get_max_speed());

       // System.out.println(p1.get_acceleration); // Выдаст ошибку, так как используются лишь методы классов, которые связаны с классом Copter

        /// Методы производных классов нельзя вызвать через ссылку базового класса Copter

        // В этих случаях возникает ошибка компиляции:
        // p1.set_acceleration(10);
        // p2.load_cargo(2);
        // p3.start_recording();
    }
}