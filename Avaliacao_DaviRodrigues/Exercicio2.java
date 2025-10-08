package Avaliacao_DaviRodrigues;

import java.util.Scanner;

public class Exercicio2 {

    public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);
            double x0,y0,a,b,c,numerador,denominador,distancia;

            System.out.println("Informe a coordenada de x0: ");
             x0 = entrada.nextDouble();

            System.out.println("Informe a coordenada de y0 : ");
             y0 = entrada.nextDouble();

            System.out.println("Digite o coeficiente a da reta: ");
             a = entrada.nextDouble();

            System.out.println("Digite o coeficiente b da reta: ");
             b = entrada.nextDouble();

            System.out.println("Digite o coeficiente c da reta: ");
             c = entrada.nextDouble();

             numerador = Math.abs(a * x0 + b * y0 + c);
             denominador = Math.sqrt(a * a + b * b);

            if (denominador == 0) {
                System.out.println("Erro: o valor da reta é invalido (a² + b² = 0).");
            } else {
                 distancia = numerador / denominador;
                System.out.printf("A distância do ponto P até a reta é: %.4f ", distancia);
            }
        }
    }


