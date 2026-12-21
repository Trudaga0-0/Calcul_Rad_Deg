package Heir_Quadcopter;

/// Базовый класс, является родителем Racing, Cargo, Cinema
public class Copter {
    /// Константа, лимит максимальной скорости дрона
    private static final double MAX_SPEED_LIMIT = 150.0;
    private static final double MAX_BATTERY_LIMIT = 30000;

    // battery - ёмкость батареи
    // max_speed - максимальная скорость дрона (private - чтобы нельзя было изменить из другой части программы)
    // model - модель дрона
    private double battery;
    private double max_speed;
    public String model;

    /// Конструктор без параметров с изначальными данными
    Copter(){
        set_battery(550);
        set_max_speed(60);
        model = "Mobula 8";
    }

    /// Конструктор с параметрами
    // На вход принимаем battery (ёмкость батареи), max_speed (max скорость), model (модель)
    Copter(double battery,double max_speed, String model){
        // вызываем сеттеры, чтобы значения проверялись и в конструкторе
        set_battery(battery);
        set_max_speed(max_speed);
        this.model = model;
    }

    /// Геттер для батареи
    public double get_battery(){
        return battery;
    }

    /// Геттер для max скорости
    public double get_max_speed(){
        return max_speed;
    }

    /// Сеттер для обработки ёмкости батареи
    // На вход принимаем ёмкость батареи
    public void set_battery(double battery){
        if(battery <= 0 || battery > MAX_BATTERY_LIMIT){
            throw new IllegalArgumentException("Ёмкость батареи должна быть в диапазоне (0; " + MAX_BATTERY_LIMIT + "]");
        }
        this.battery =battery;
    }

    /// Сеттер для обработки max скорости
    // На вход принимаем max скорость
    public void set_max_speed(double max_speed){
        if(max_speed <= 0 || max_speed > MAX_SPEED_LIMIT){
            throw new IllegalArgumentException("Максимальная скорость должна быть в диапазоне (0; " + MAX_SPEED_LIMIT + "]");
        }
        this.max_speed = max_speed;

    }

    /// toString для вывода результата
    // переопределение метода toString из базового класса
    // переопределение - это создание новой версии метода с другим телом(реализацией), но с таким же заголовком
    @Override
    public String toString(){
        return String.format("battery = %.2f; max_speed = %.2f; model = %s;", battery, max_speed, model);
    }
}
