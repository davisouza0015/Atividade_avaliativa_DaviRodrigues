package Avaliacao_DaviRodrigues;
import java.util.Scanner;

public class PontoPrincipal {

    public static double distanciaEuclidiana(Ponto A, Ponto B) {
        double dx = B.getX() - A.getX();
        double dy = B.getY() - A.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Informe a coordenada X do ponto A: ");
        double xa = entrada.nextDouble();
        System.out.print("Informe a coordenada y do ponto A: ");
        double ya = entrada.nextDouble();

        System.out.print("Informe a coordenada x do ponto B: ");
        double xb = entrada.nextDouble();
        System.out.print("Informe a coordenada y do ponto B: ");
        double yb = entrada.nextDouble();

        Ponto pontoA = new Ponto(xa, ya);
        Ponto pontoB = new Ponto(xb, yb);

        double distancia = distanciaEuclidiana(pontoA, pontoB);

        System.out.println("Ponto A: " + pontoA);
        System.out.println("Ponto B: " + pontoB);
        System.out.printf("A distância euclidiana entre A e B é : %.4f\n", distancia);

    }
}
