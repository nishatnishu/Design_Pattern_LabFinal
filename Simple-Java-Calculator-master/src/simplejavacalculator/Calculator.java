/**
 * @name        Simple Java Calculator
 * @package     ph.calculator
 * @file        Main.java
 * @author      SORIA Pierre-Henry
 * @email       pierrehs@hotmail.com
 * @link        http://github.com/pH-7
 * @copyright   Copyright Pierre-Henry SORIA, All Rights Reserved.
 * @license     Apache (http://www.apache.org/licenses/LICENSE-2.0)
 */

package simplejavacalculator;

import static java.lang.Float.NaN;
import static java.lang.Math.pow;

/*public class Calculator {

    public enum BiOperatorModes {
        normal, add, minus, multiply, divide , xpowerofy 
    }

    public enum MonoOperatorModes {
        square, squareRoot, oneDividedBy, cos, sin, tan, log, rate, abs, ln,
    }

    private Double num1, num2;
    private BiOperatorModes mode = BiOperatorModes.normal;

    private Double calculateBiImpl() {
        if (mode.equals(BiOperatorModes.normal)) {
            return num2;
        }
        if (mode.equals(BiOperatorModes.add)) {
            if (num2 != 0) {
                return num1 + num2;
            }

            return num1;
        }
        if (mode.equals(BiOperatorModes.minus)) {
            return num1 - num2;
        }
        if (mode.equals(BiOperatorModes.multiply)) {
            return num1 * num2;
        }
        if (mode.equals(BiOperatorModes.divide)) {
            return num1 / num2;
        }
        if (mode.equals(BiOperatorModes.xpowerofy)) {
            return pow(num1,num2);
        }

        // never reach
        throw new Error();
    }

    public Double calculateBi(BiOperatorModes newMode, Double num) {
        if (mode.equals(BiOperatorModes.normal)) {
            num2 = 0.0;
            num1 = num;
            mode = newMode;
            return NaN;
        } else {
            num2 = num;
            num1 = calculateBiImpl();
            mode = newMode;
            return num1;
        }
    }

    public Double calculateEqual(Double num) {
        return calculateBi(BiOperatorModes.normal, num);
    }

    public Double reset() {
        num2 = 0.0;
        num1 = 0.0;
        mode = BiOperatorModes.normal;

        return NaN;
    }

    
    public Double calculateMono(MonoOperatorModes newMode, Double num) {
        if (newMode.equals(MonoOperatorModes.square)) {
            return num * num;
        }
        if (newMode.equals(MonoOperatorModes.squareRoot)) {
            return Math.sqrt(num);
        }
        if (newMode.equals(MonoOperatorModes.oneDividedBy)) {
            return 1 / num;
        }
        if (newMode.equals(MonoOperatorModes.cos)) {
            return Math.cos(Math.toRadians(num));
        }
        if (newMode.equals(MonoOperatorModes.sin)) {
            return Math.sin(Math.toRadians(num));
        }
        if (newMode.equals(MonoOperatorModes.tan)) {
            if (num == 0 || num % 180 == 0 ) {
                return 0.0;
            }
            if (num % 90 == 0.0 && num % 180 != 0.0) {
                return NaN;
            }

            return Math.tan(Math.toRadians(num));
        }
        if (newMode.equals(MonoOperatorModes.log)) {
            return log10(num);
        }
        if (newMode.equals(MonoOperatorModes.ln)) {
            return log(num);
        }
        if (newMode.equals(MonoOperatorModes.rate) ) {
            return num / 100;
        }
        if (newMode.equals(MonoOperatorModes.abs)){
            return Math.abs(num);
        }

        // never reach
        throw new Error();
    }

}*/
//Extract the method of the Calculator.java And Applying 'Strategy Method Desing Pattern'
public class Calculator{
    public Double calculateMono(MonoOperatorModes monoOperatorModes, Double reader) {
        return reader;
    }

    public Double calculateBi(BiOperatorModes biOperatorModes, Double reader) {
    }

    public enum BiOperatorModes {
        normal, add, minus, multiply, divide , xpowerofy
    }

    public enum MonoOperatorModes {
        square, squareRoot, oneDividedBy, cos, sin, tan, log, rate, abs, ln,
    }

    private Double num1, num2;
    private BiOperatorModes mode = BiOperatorModes.normal;
}


interface CalcualteNormal{
    Double normal();
    double add();
    double minus();

}
interface ExtraOperation{
    double multiply();
    double xpowerofy();
    double division();
}

public class Calcutation extends Calculator implements CalcualteNormal{
    private Double num1, num2;
    private BiOperatorModes mode = BiOperatorModes.normal;
    void Calcutation(double num1, num2){
        this.num1= num1;
        this.num2= num2;
    }
    public Double normal(){
        return num2;
    }
    public double add(){
        return num1+num2;
    }
    public double minus(){
        return num1-num2;
    }
}
public class Exponential extends Calculator implements ExtraOperation{
    private double num1, num2;
    private BiOperatorModes mode = BiOperatorModes.normal;
    void Calcutation(double num1, num2){
        this.num1= num1;
        this.num2= num2;
    }
    public double multiply(){
        return num1*num2;
    }
    public double xpowerofy(){
        return pow(num1,num2);
    }

    @Override
    public double division() {
        return num1 / num2;
    }
}
//Smell 2 :Applyin the State Method Desing pattern in "calculateMono" Method:

interface ClaculateMono{
    double handle(double num);
}
// Concrete State: Multiplication
class Multiplicaton implements ClaculateMono{
    private double num;
    Multiplicaton(double num){
        this.num = num;
    }
    public double handle(double num   ){
        return num * num;
    }
    // Concrete State: squareRoot
    class Square implements ClaculateMono{
        private double num;
        Square(double num){
            this.num = num;
        }
        public double handle(double num   ){
            return Math.sqrt(num);
        }

        // Concrete State: Division
        class oneDividedBy implements ClaculateMono{
            private double num;
            oneDividedBy(double num){
                this.num = num;
            }
            public double handle(double num   ){
                return 1 / num;
            }
            // Concrete State: MonoOperatorModes
            class MonoOperatorModes implements ClaculateMono{
                private double num;
                MonoOperatorModes(double num){
                    this.num = num;
                }
                public double handle(double num   ){
                    if (num == 0 || num % 180 == 0 ) {
                        return 0.0;
                    }
                    if (num % 90 == 0.0 && num % 180 != 0.0) {
                        return NaN;
                    }
                }

            }

