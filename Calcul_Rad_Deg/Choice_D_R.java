package Calcul_Rad_Deg;

public class Choice_D_R {
    public static double choice(char Choice,double Radius,double result){
        switch(Choice){
            case '+':

                //Вводим градусы
                double Degrees = Input_and_Calculation.degree();
                AutoTest.TestDegree(Degrees);

                // Перевод в радианы
                double DegreesToRad = (Math.PI / 180.0) * Degrees;

                // Считаем площадь сектора
                result = Input_and_Calculation.Result(DegreesToRad,Radius);
                AutoTest.TestResult(result);

                break;
            case '-':

                // Просим ввести радианы
                double Rad = Input_and_Calculation.rad();
                AutoTest.TestRad(Rad);

                // Считаем площадь сектора
                result = Input_and_Calculation.Result(Rad,Radius);
                AutoTest.TestResult(result);
                break;
        }

        return result;
    }
}
