package Heir_Quadcopter;

/// Дрон для съёмки
/// Дочерний класс является наследником класса Copter и берёт из него все поля и методы (extends)
// в классе есть 3 унаследованных поля из класса Copter
// в классе есть 5 унаследованных методов из класса Copter (get_battery, get_max_speed, set_battery, set_max_speed, toString)
public class Cinema_copter extends Copter {
    // camera_resolution - разрешение камеры, например "1080p" или "4K"
    // recording - идёт ли сейчас запись
    private String camera_resolution;
    private boolean recording;

    /// Конструктор без параметров с изначальными данными
    Cinema_copter() {
        // здесь будет происходить неявный автоматический вызов конструктора базового класса
        set_camera_resolution("1080p");
        recording = false;
    }

    /// Конструктор с параметрами
    // На вход принимаем camera_resolution (разрешение камеры)
    Cinema_copter(String camera_resolution) {
        // здесь будет происходить неявный автоматический вызов конструктора базового класса
        set_camera_resolution(camera_resolution);
        recording = false;
    }

    /// Конструктор с параметрами из родителя + свои
    // На вход принимаем battery (ёмкость батареи), max_speed (max скорость), model (модель)
    // и camera_resolution (разрешение камеры)
    Cinema_copter(double battery, double max_speed, String model, String camera_resolution) {
        super(battery, max_speed, model); // вызов конструктора базового класса
        set_camera_resolution(camera_resolution);
        recording = false; // при создании запись выключена
    }

    /// Геттер для разрешения камеры
    public String get_camera_resolution() {
        return camera_resolution;
    }

    /// Геттер для состояния записи
    public boolean get_recording() {
        return recording;
    }

    /// Сеттер для обработки разрешения камеры
    // На вход принимаем camera_resolution (разрешение)
    public void set_camera_resolution(String camera_resolution) {
        if (camera_resolution == null || camera_resolution.isBlank()) {
            throw new IllegalArgumentException("Разрешение камеры не может быть пустым");
        }
        // менять разрешение во время записи нельзя
        if (recording) {
            throw new IllegalStateException("Нельзя менять разрешение во время записи");
        }
        this.camera_resolution = camera_resolution;
    }

    /// Начать запись
    public void start_recording() {
        if (recording) {
            System.out.println("Запись уже идёт");
            return;
        }
        recording = true;
        System.out.println("Запись началась (" + camera_resolution + ")");
    }

    /// Остановить запись
    public void stop_recording() {
        if (!recording) {
            System.out.println("Запись не идёт");
            return;
        }
        recording = false;
        System.out.println("Запись остановлена");
    }

    /// toString для вывода результата
    // переопределение метода toString из базового класса
    @Override
    public String toString() {
        // super.toString() - вызываем метод toString из базового класса
        return super.toString() + String.format(" camera_resolution = %s; is_recording = %b;", camera_resolution, recording);
    }
}
