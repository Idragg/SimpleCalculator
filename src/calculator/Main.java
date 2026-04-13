package calculator;

import calculator.model.Calculator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        Scanner keyboard = new Scanner(System.in);

        // 1. Mooie header
        System.out.println("===============================");
        System.out.println("    JAVA CALCULATOR READY      ");
        System.out.println("===============================");

        // 2. Input vragen
        System.out.print("Voer het eerste getal in: ");
        double n1 = keyboard.nextDouble();

        System.out.print("Voer het tweede getal in: ");
        double n2 = keyboard.nextDouble();

        System.out.print("Kies een operator (+, -, *, /): ");
        char operator = keyboard.next().charAt(0);

        // 3. De Switch die je Calculator-methodes gebruikt
        // Let op: we casten n1 en n2 naar (int) voor de add/sub methodes uit jouw model
        double resultaat = switch (operator) {
            case '+' -> calc.add((int)n1, (int)n2);
            case '-' -> calc.sub((int)n1, (int)n2);
            case '*' -> calc.multi(n1, n2);
            case '/' -> calc.div(n1, n2);
            default ->{
                System.out.println("Fout: Ongeldige operator!");
                yield Double.NaN; // 'Not a Number' aangeven als het misgaat
            }

        };

        // 4. Resultaat tonen
        System.out.println("-------------------------------");
        if (Double.isNaN(resultaat)) {
            System.out.println("Berekening kon niet worden uitgevoerd.");
        } else {
            System.out.printf("Resultaat: %.2f %c %.2f = %.2f%n", n1, operator, n2, resultaat);
        }
        System.out.println("===============================");

        keyboard.close();
    }
}