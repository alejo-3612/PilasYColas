package pilasycolas;

import java.util.*;
class Punto10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        Queue<Integer> cola = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            cola.add(sc.nextInt());
        }

        System.out.println("Cola inicial: " + cola);

        for (int i = 1; i <= k; i++) {
            int frente = cola.poll();
            cola.add(frente);
            System.out.println("Rotación " + i + ":  " + cola);
        }

        StringBuilder resultado = new StringBuilder();
        for (int num : cola) {
            resultado.append(num).append(" ");
        }
        System.out.println("Resultado: " + resultado.toString().trim());
    }
}