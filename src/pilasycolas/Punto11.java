package pilasycolas;

import java.util.*;

class Punto11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Queue<Integer> cola    = new LinkedList<>();
        Queue<Integer> pares   = new LinkedList<>();
        Queue<Integer> impares = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            cola.add(sc.nextInt());
        }

        while (!cola.isEmpty()) {
            int num = cola.poll();
            if (num % 2 == 0) {
                pares.add(num);
            } else {
                impares.add(num);
            }
        }

        while (!pares.isEmpty()) {
            cola.add(pares.poll());
        }
        while (!impares.isEmpty()) {
            cola.add(impares.poll());
        }

        while (!cola.isEmpty()) {
            System.out.print(cola.poll() + " ");
        }
    }
}