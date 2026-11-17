package Class_Task_Cone;

public class Cone{
    private double height, radius;

    ///Конструктор - метод инициализирующий объект
    public Cone(double height_cone,double radius_cone){
        set_height(height_cone);
        set_radius(radius_cone);
    }

    ///Конструктор - метод инициализирующий объект
    public Cone(){
        height = 1.0;
        radius = 1.0;
    }

    /// Сеттер для высоты
    // height_cone - высота должна быть > 0
    // бросает исключение IllegalArgumentException, если высота < 0
    public void set_height(double height_cone){
        if (height_cone < 0 ) //Предусловие (проверка - требования к входным данным)
            throw new IllegalArgumentException("Ошибка: высота должна быть положительной, ваше значение: " + height_cone);
        height = height_cone;
    }

    /// Сеттер для радиуса
    // radius_cone - радиус должен быть > 0
    // бросает исключение IllegalArgumentException, если радиус < 0
    public void set_radius(double radius_cone) {
        if (radius_cone < 0) //Предусловие (проверка - требования к входным данным)
            throw new IllegalArgumentException("Ошибка: радиус должен быть положительным, ваше значение: " + radius_cone);
        radius = radius_cone;
    }


    //    // Возвращает строковую ифнормацию которая хранится в объекте
    //    public String toString(){
    //        String info = String.format("Высота %.2f ; Радиус %.2f: ", height);
    //        return info;
    //    }

    /// Геттер для Длины
    public double get_height(){
        return height;
    }

    /// Геттер для радиуса
    public double get_radius(){
        return radius;
    }

    /// Функция для вычисления площади основания по формуле S_осн = pi * radius^2
    // На вход принимаем radius - радиус основания конуса
    public double S_base(double radius){
        double S_base_formula = Math.PI * radius * radius;

        return  S_base_formula;
    }

    /// Функция для нахождения площади боковой поверхности по формуле S_бок = pi * radius * long
    // long - длинна боковой поверхности конуса, находится по теореме Пифагора
    // На вход принимаем height - высота конуса, radius - радиус основания конуса
    public double S_side(double height,double radius){
        double S_side_formula = Math.PI * radius * Formula.Pifagor_hypotenuse(height,radius);
        return S_side_formula;
    }

    /// Функция для вычисления объёма конуса по формуле V = 1/3 * pi * radius^2 * height
    // V - объём конуса
    // На вход принимаем height - высота конуса, radius - радиус основания конуса
    public double Volum(double height,double radius){
        double Volum_cone = 1.0/3.0 * Math.PI * (radius*radius) * height;
        return Volum_cone;
    }
}


