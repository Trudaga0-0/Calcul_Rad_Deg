package Class_Task_Cone;

//Для тестов java -ea Class_Task_Cone.Test

//Класс для тестов
public class Test {
    public static void main(String[] args) {
        testS_base();
        testVolum();
        testS_side();
        testPifagor();
        testSetters();
        System.out.println("Все тесты пройдены");
    }

    //Площадь основания S = pi*r^2
    static void testS_base() {
        Cone c1 = new Cone(1, 2);
        assert Math.abs(c1.S_base(2) - Math.PI * 4) < 1e-9 : "Ошибка S_base";
    }

    // Объём V =(1/3)*pi*r^2*h
    static void testVolum() {
        Cone c1 = new Cone(3, 2);
        assert Math.abs(c1.Volum(3, 2) - (1.0/3.0)*Math.PI*4*3) < 1e-9 : "Ошибка Volum";
        assert c1.Volum(3, 2) != 0.0 : "Ошибка Volum не должен быть 0";
    }

    //площадь боковой поверхности S= pi*r*sqrt(h^2+r^2)
    static void testS_side() {
        Cone c1 = new Cone(3, 4);
        assert Math.abs(c1.S_side(3, 4) - Math.PI*4*5) < 1e-9 : "Ошибка S_side";
    }

    //Пифагор
    static void testPifagor() {
        assert Math.abs(Formula.Pifagor_hypotenuse(3, 4) - 5.0) < 1e-9 : "Ошибка 3-4-5";
        assert Math.abs(Formula.Pifagor_hypotenuse(0, 0) - 0.0) < 1e-9 : "Ошибка 0-0-0";
    }

    //Сеттеры и исключения
    static void testSetters() {
        Cone c1 = new Cone();
        c1.set_radius(5);
        c1.set_height(7);
        assert c1.get_radius() == 5 : "Ошибка get_radius";
        assert c1.get_height() == 7 : "Ошибка get_height";

        //Проверка, что методы бросают исключения
        try {
            c1.set_radius(-1);
            assert false : "Ошибка нет исключения radius=-1";
        } catch (IllegalArgumentException e) { }

        try {
            c1.set_height(-1);
            assert false : "Ошибка нет исключения height=-1";
        } catch (IllegalArgumentException e) { }
    }
}