package Heir_Quadcopter;

/// Гоночный дрон
/// Дочерний класс является наследником класса Copter и берёт из него все поля и методы (extends)
// поля родителя приватные, поэтому доступ к ним идёт через геттеры и сеттеры (model - public)
// также наследуются методы take_off, land, fly, get_battery_consumption, charge_battery, toString
public class Racing_copter extends Copter{
    /// Константа максимального ускорения
    private static final double MAX_ACCELERATION = 50.0;

    // turbo_mode - мод, для быстрых полётов
    // acceleration - ускорение, нужно для вычисления разгона дрона
    private boolean turbo_mode;
    private double acceleration;

    Racing_copter(){
        // здесь будет происходить неявный автоматический вызов конструктора базового класса
        turbo_mode = false;
        set_acceleration(3.5);
    }

    /// Конструктор с параметрами
    // На вход принимаем turbo_mode (турбо режим) и acceleration (ускорение)
    Racing_copter(boolean turbo_mode , double acceleration){
        // здесь будет происходить неявный автоматический вызов конструктора базового класса
        this.turbo_mode = turbo_mode;
        set_acceleration(acceleration); // через сеттер, чтобы ускорение проверялось
    }

    // Конструктор с параметрами из родителя + свои
    // На вход принимаем battery (ёмкость батареи), max_speed (max скорость), model (модель)
    // turbo_mode (турбо режим) и acceleration (ускорение)
    Racing_copter(double battery,double max_speed, String model, boolean turbo_mode, double acceleration){
        super(battery, max_speed, model); // вызов конструктора базового класса
        this.turbo_mode = turbo_mode;
        set_acceleration(acceleration); // через сеттер, чтобы ускорение проверялось
    }

    /// Геттер для ускорения
    public double get_acceleration(){
        return acceleration;
    }

    /// Геттер для турбо режима
    public boolean get_turbo_mode(){
        return turbo_mode;
    }

    /// Сеттер для турбо режима
    // На вход принимаем turbo_mode (true - включить, false - выключить)
    public void set_turbo_mode(boolean turbo_mode){
        this.turbo_mode = turbo_mode;
    }

    /// Сеттер для обработки на максимальное ускорение
    // На вход принимаем acceleration (ускорение)
    public void set_acceleration(double acceleration){
        if(acceleration <= 0 || acceleration > MAX_ACCELERATION){
            throw new IllegalArgumentException("Ускорение должно быть в диапазоне (0; " + MAX_ACCELERATION + "]");
        }
        this.acceleration =acceleration;
    }

    /// Включение турбо режима
    public void enable_turbo(){
        set_turbo_mode(true);
        System.out.println("Турбо режим включён");
    }

    /// Полёт гоночного дрона
    // На вход принимаем distance (расстояние в метрах)
    // Выводим как прошёл полёт
    @Override
    public void fly(double distance){
        super.fly(distance);
        if(turbo_mode){
            System.out.println("Полёт прошёл в турбо режиме");
        }
    }

    /// Расход заряда гоночного дрона: в 1.5 раза больше базового, в турбо режиме - в 2 раза
    @Override
    public double get_battery_consumption() {
        double multi = 1.5;
        if (turbo_mode) {
            multi = 2.0;
        }
        return super.get_battery_consumption() * multi;
    }

    /// toString для вывода результата
    // переопределение метода toString из базового класса
    // переопределение - это создание новой версии метода с другим телом(реализацией), но с таким же заголовком
    @Override
    public String toString() {
        // super.toString() - вызываем метод toString из базового класса
        return super.toString() + String.format(" turbo_mode = %b; acceleration = %.2f;", turbo_mode, acceleration);
    }

}
