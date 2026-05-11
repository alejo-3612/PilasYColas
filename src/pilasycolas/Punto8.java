package pilasycolas;

import java.util.*;

public class Punto8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Stack<String> pila = new Stack<>();

        for (int i = 0; i < n; i++) {
            String op = sc.next();
            if (op.equals("DESHACER")) {
                if (!pila.isEmpty()) pila.pop();
            } else {
                pila.push(op);
            }
        }

        System.out.println(String.join(" ", pila));
    }
}
