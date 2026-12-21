package Heir_Quadcopter;

/// Класс для тестирования всех видов дронов
public class Test_copter {

    // Главный метод программы
    public static void main(String[] args) {
        test_сopter();
        test_racing();
        test_cargo();
        test_cinema();

        // Вывод сообщения об успешном прохождении тестов
        System.out.println("Все тесты пройдены!");
    }

    /// Метод тестирования базового класса Copter
    static void test_сopter() {
        Copter c = new Copter();
        // Проверка начальной ёмкости батареи
        assert c.get_battery() == 550 : "Ошибка батареи";
        // Проверка начальной максимальной скорости
        assert c.get_max_speed() == 60 : "Ошибка скорости";
        // Проверка названия модели дрона
        assert c.model.equals("Mobula 8") : "Ошибка модели";

        c.set_battery(30000);
        c.set_max_speed(150);
        // Проверка изменения ёмкости батареи
        assert c.get_battery() == 30000;
        // Проверка изменения максимальной скорости
        assert c.get_max_speed() == 150;

        // Переменная для проверки возникновения исключения
        boolean error = false;
        try {
            // Отрицательная ёмкость батареи
            c.set_battery(-1);
        }catch (IllegalArgumentException e){
            // Исключение было успешно перехвачено
            error = true;
        }
        // Проверка возникновения исключения
        assert error : "Отрицательная батарея разрешена";

        // Сброс переменной перед следующей проверкой
        error = false;

        try {
            // Скорость выше допустимой
            c.set_max_speed(151);
        }catch (IllegalArgumentException e) {
            error = true;
        }
        // Проверка ограничения максимальной скорости
        assert error : "Превышение скорости разрешено";
    }

    /// Метод тестирования класса Racing_copter
    static void test_racing() {
        Racing_copter r = new Racing_copter(400, 30, "Mobula 7", true, 3.5);
        // Проверка ёмкости батареи
        assert r.get_battery() == 400;
        // Проверка максимальной скорости
        assert r.get_max_speed() == 30;
        // Проверка названия модели
        assert r.model.equals("Mobula 7");
        // Проверка включённого турборежима
        assert r.turbo_mode;
        // Проверка начального ускорения
        assert r.get_acceleration() == 3.5;

        r.set_acceleration(50);
        // Проверка изменения ускорения
        assert r.get_acceleration() == 50;

        // Переменная для проверки возникновения исключения
        boolean error = false;
        try {
            // Попытка установить ускорение выше допустимого
            r.set_acceleration(51);
        }catch (IllegalArgumentException e) {
            error = true;
        }
        // Проверка ограничения максимального ускорения
        assert error : "Превышение ускорения разрешено";
    }

    /// Метод тестирования класса Cargo_copter
    static void test_cargo() {
        Cargo_copter c = new Cargo_copter();
        // Проверка нчальной максимальной грузоподъёмности
        assert c.get_max_payload() == 2.0;
        // Проверка отсутствия груза при создании дрона
        assert c.get_current_payload() == 0;

        c.set_max_payload(5);
        c.load_cargo(2);
        // Проверка текущего веса груза
        assert c.get_current_payload() == 2;

        c.load_cargo(3);
        // Проверка общего веса груза после загрузки
        assert c.get_current_payload() == 5;

        // Переменная для проверки возникновения исключения
        boolean error = false;
        try {
            // Груз сверх допустимого веса
            c.load_cargo(1);
        }catch (IllegalArgumentException e) {
            error = true;
        }
        // Проверка запрета перегруза дрона
        assert error : "Перегруз разрешён";
        // Проверка того, что вес груза не изменился после ошибки
        assert c.get_current_payload() == 5;

        // Сброс переменной перед следующей проверкой
        error = false;

        try {
            // Попытка установить грузоподъёмность ниже текущего веса груза
            c.set_max_payload(4);
        }catch (IllegalArgumentException e) {
            error = true;
        }
        // Проверка ограничения изменения грузоподъёмности
        assert error : "Лимит меньше текущего груза";
        // Полная разгрузка дрона

        c.drop_cargo();
        // Проверка отсутствия груза после разгрузки
        assert c.get_current_payload() == 0;
    }

    /// Метод тестирования класса Cinema_copter
    static void test_cinema() {
        Cinema_copter c = new Cinema_copter();
        // Проверка начального разрешения камеры
        assert c.get_camera_resolution().equals("1080p");
        // Проверка того, что запись изначально выключена
        assert !c.get_recording();

        c.set_camera_resolution("4K");
        // Проверка изменения разрешения камеры
        assert c.get_camera_resolution().equals("4K");

        c.start_recording();
        // Проверка того, что запись включена
        assert c.get_recording();

        // Переменная для проверки возникновения исключения
        boolean error = false;
        try {
            // Попытка изменить разрешение камеры во время записи
            c.set_camera_resolution("8K");
        }catch (IllegalStateException e) {
            error = true;
        }
        // Проверка запрета изменения разрешения во время записи
        assert error : "Разрешение изменено во время записи";
        // Проверка сохранения предыдущего разрешения камеры
        assert c.get_camera_resolution().equals("4K");

        // Остановка записи видео
        c.stop_recording();
        // Проверка того, что запись выключена
        assert !c.get_recording();
    }
}