package Heir_Quadcopter;

/// Грузовой дрон
/// Дочерний класс является наследником класса Copter и берёт из него все поля и методы (extends)
// поля родителя приватные, поэтому доступ к ним идёт через геттеры и сеттеры (model - public)
// также наследуются методы take_off, land, fly, get_battery_consumption, charge_battery, toString
public class Cargo_copter extends Copter {
    /// Константа, лимит грузоподъёмности дрона (кг)
    private static final double MAX_PAYLOAD_LIMIT = 10.0;

    // max_payload - максимальная грузоподъёмность (кг)
    // current_payload - масса груза, который дрон везёт сейчас (кг)
    private double max_payload;
    private double current_payload;

    /// Конструктор без параметров с изначальными данными
    Cargo_copter() {
        // здесь будет происходить неявный автоматический вызов конструктора базового класса
        set_max_payload(2.0);
        current_payload = 0;
    }

    /// Конструктор с параметрами
    // На вход принимаем max_payload (максимальная грузоподлъёмность)
    Cargo_copter(double max_payload) {
        // здесь будет происходить неявный автоматический вызов конструктора базового класса
        set_max_payload(max_payload);
        current_payload = 0;
    }

    /// Конструктор с параметрами из родителя + свои
    // На вход принимаем battery (ёмкость батареи), max_speed (max скорость), model (модель) и max_payload (максимальная грузоподъёмность)
    Cargo_copter(double battery, double max_speed, String model, double max_payload) {
        super(battery, max_speed, model); // вызов конструктора базового класса
        set_max_payload(max_payload);
        current_payload = 0; // при создании дрон без груза
    }

    /// Геттер для максимальной грузоподъёмности
    public double get_max_payload() {
        return max_payload;
    }

    /// Геттер для текущей массы груза
    public double get_current_payload() {
        return current_payload;
    }

    /// Сеттер для обработки максимальной грузоподъёмности
    // На вход принимаем max_payload (кг)
    public void set_max_payload(double max_payload) {
        if (max_payload <= 0 || max_payload > MAX_PAYLOAD_LIMIT) {
            throw new IllegalArgumentException("Грузоподъёмность должна быть в диапазоне (0; " + MAX_PAYLOAD_LIMIT + "]");
        }
        // нельзя уменьшить грузоподъёмность ниже массы уже загруженного груза
        if (max_payload < current_payload) {
            throw new IllegalArgumentException("Грузоподъёмность меньше текущего груза: " + current_payload);
        }
        this.max_payload = max_payload;
    }

    /// Загрузка груза
    // На вход принимаем kg (масса добавляемого груза)
    public void load_cargo(double kg) {
        if (kg <= 0) {
            throw new IllegalArgumentException("Масса груза должна быть больше 0");
        }
        if (current_payload + kg > max_payload) {
            throw new IllegalArgumentException("Перегруз! Можно добавить не более: " + (max_payload - current_payload) + " кг");
        }
        current_payload += kg;
    }

    /// Сброс груза (дрон становится пустым)
    public void drop_cargo() {
        current_payload = 0;
    }

    /// Взлёт грузового дрона
    @Override
    public void take_off(){
        System.out.println("Вес груза на борту: " + current_payload + " кг");
        super.take_off();
    }

    /// Полёт грузового дрона
    // На вход принимаем distance (расстояние в метрах)
    // Выводим как прошёл полёт
    @Override
    public void fly(double distance){
        super.fly(distance);
        if(current_payload > 0){
            System.out.println("Груз перевезён: " + current_payload + " кг");
        }
    }

    /// Расход заряда: чем тяжелее груз, тем больше расход (при полной загрузке - в 2 раза)
    @Override
    public double get_battery_consumption(){
        return super.get_battery_consumption() * (1 + current_payload / max_payload);
    }

    /// toString для вывода результата
    // переопределение метода toString из базового класса
    @Override
    public String toString() {
        // super.toString() - вызываем метод toString из базового класса
        return super.toString() + String.format(" max_payload = %.2f; current_payload = %.2f;", max_payload, current_payload);
    }

}
