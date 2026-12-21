package Heir_Quadcopter;

/// Гоночный дрон
/// Дочерний класс является наследником класса Copter и берёт из него все поля и методы (extends)
// в классе есть 3 унаследованных поля из поля Copter
// в классе есть 5 унаследованных поля из поля Copter (get_battery, get_max_speed, set_battery, set_max_speed, toString)
public class Racing_copter extends Copter{
    /// Константа максимального ускорения
    private static final double MAX_ACCELERATION = 50.0;

    // turbo_mode - мод, для быстрых полётов
    // acceleration - ускорение, нужно для вычисления разгона дрона
    public boolean turbo_mode;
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

    /// Сеттер для обработки на максимальное ускорение
    // На вход принимаем acceleration (ускорение)
    public void set_acceleration(double acceleration){
        if(acceleration <= 0 || acceleration > MAX_ACCELERATION){
            throw new IllegalArgumentException("Ускорение должно быть в диапазоне (0; " + MAX_ACCELERATION + "]");
        }
        this.acceleration =acceleration;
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
