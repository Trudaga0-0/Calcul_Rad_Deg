package Heir_Quadcopter;

/// Базовый класс, является родителем Racing, Cargo, Cinema
public class Copter {
    /// Константа, лимит максимальной скорости дрона
    private static final double MAX_SPEED_LIMIT = 150.0;
    private static final double MAX_BATTERY_LIMIT = 30000;
    /// Константа, базовый расход заряда на 1 метр полёта (мА·ч)
    private static final double BASE_CONSUMPTION = 0.1;

    // battery - ёмкость батареи
    // max_speed - максимальная скорость дрона (private - чтобы нельзя было изменить из другой части программы)
    // model - модель дрона
    private double battery;
    private double max_speed;
    public String model;
    // charge - остаток заряда батареи
    // flying - находится ли дрон в воздухе
    private double charge;
    private boolean flying;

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

    /// Геттер для остатка заряда
    public double get_charge(){
        return charge;
    }

    /// Геттер для состояния полёта
    public boolean get_flying(){
        return flying;
    }

    /// Сеттер для обработки ёмкости батареи
    // На вход принимаем ёмкость батареи
    public void set_battery(double battery){
        // менять батарею в полёте нельзя
        if(flying){
            throw new IllegalStateException("Нельзя менять батарею в полёте");
        }
        if(battery <= 0 || battery > MAX_BATTERY_LIMIT){
            throw new IllegalArgumentException("Ёмкость батареи должна быть в диапазоне (0; " + MAX_BATTERY_LIMIT + "]");
        }
        this.battery =battery;
        charge = battery; // новая батарея полностью заряжена
    }

    /// Сеттер для обработки max скорости
    // На вход принимаем max скорость
    public void set_max_speed(double max_speed){
        if(max_speed <= 0 || max_speed > MAX_SPEED_LIMIT){
            throw new IllegalArgumentException("Максимальная скорость должна быть в диапазоне (0; " + MAX_SPEED_LIMIT + "]");
        }
        this.max_speed = max_speed;

    }

    /// Взлёт
    public void take_off(){
        if(flying){
            System.out.println("Дрон уже в воздухе");
            return;
        }
        if(charge <= 0){
            throw new IllegalStateException("Батарея разряжена");
        }
        flying = true;
        System.out.println("Дрон взлетел");
    }

    /// Посадка
    public void land(){
        if(!flying){
            System.out.println("Дрон уже на земле");
            return;
        }
        flying = false;
        System.out.println("Дрон приземлился");
    }

    /// Полёт
    // На вход принимаем distance (расстояние в метрах)
    public void fly(double distance){
        if(distance <= 0){
            throw new IllegalArgumentException("Расстояние должно быть больше 0");
        }
        if(!flying){
            throw new IllegalStateException("Сначала нужно взлететь");
        }
        // расход зависит от типа дрона
        double need = distance * get_battery_consumption();
        if(need > charge){
            throw new IllegalStateException("Не хватает заряда на такое расстояние");
        }
        charge -= need;
        System.out.println("Дрон пролетел " + distance + " м");
    }

    /// Расход заряда на 1 метр полёта
    public double get_battery_consumption(){
        return BASE_CONSUMPTION;
    }

    /// Зарядка батареи до полной (только на земле)
    public void charge_battery(){
        if(flying){
            throw new IllegalStateException("Нельзя заряжать в полёте");
        }
        charge = battery;
    }

    /// toString для вывода результата
    // переопределение метода toString из базового класса
    // переопределение - это создание новой версии метода с другим телом(реализацией), но с таким же заголовком
    @Override
    public String toString(){
        return String.format("battery = %.2f; charge = %.2f; max_speed = %.2f; model = %s; flying = %b;", battery, charge, max_speed, model, flying);
    }
}
