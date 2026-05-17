package org.example;
import static java.lang.Math.*;

public class Calculator {
    public static double rowXN(double x, int index){ // ряд x^n
        double result=0;
        for(int n = 1; n <= index; n++){
            result += pow(x, n);
        }
        return result;
    }
    }
    public static double rowLn(double x, double precision){ // ln(1+x)
        double result = 0;
        double variable = x;
        int n = 1;
        while (Math.abs(variable) >= precision) {
            result += variable;
            n++;
            variable = pow(-1, n + 1) * pow(x, n) / n;
        }
        return result;
    }

    public static double rowE(double x, double precision){ // e^x
        double result = 1;
        double variable = x;
        int n = 1;
        while (Math.abs(variable) >= precision){
            result += variable;
            n++;
            variable *= x / n;
        }
        return result;
    }


    public static void main(String[] args) {
        System.out.println(rowE(2,1e-9));
    }
}
