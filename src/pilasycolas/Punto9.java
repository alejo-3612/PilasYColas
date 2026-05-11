package pilasycolas;

import java.util.Scanner;
import java.util.Stack;

public class Punto9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String expresion = sc.nextLine();

        String[] datos = expresion.split(" ");

        Stack<Integer> pila = new Stack<>();

        for (int i = 0; i < datos.length; i++) {

            String actual = datos[i];

            if ( actual.equals("+") || actual.equals("-") ||actual.equals("*") ||actual.equals("/")) {

                int b = pila.pop();
                int a = pila.pop();

                int resultado = 0;

                if (actual.equals("+")) {
                    resultado = a + b;
                }

                if (actual.equals("-")) {
                    resultado = a - b;
                }

                if (actual.equals("*")) {
                    resultado = a * b;
                }

                if (actual.equals("/")) {
                    resultado = a / b;
                }

                pila.push(resultado);

            } else {

                pila.push(Integer.parseInt(actual));

            }

        }

        System.out.println(pila.pop());

    }
}