package Class_Task_Cone;

public class Formula {

    //Функция для вычисления гипотенузы с помощью теоремы Пифагора
    //гипотенуза^2 = катет^2 + катет^2
    public static double Pifagor_hypotenuse(double height, double radius){
        double hypotenuse = Math.sqrt((height*height) + (radius*radius));
        return hypotenuse;
    }
}
