package Avaliacao_DaviRodrigues;

import java.util.Scanner;

public class Exercicio3 {
        public static void main(String[] args) {
            Scanner entrada = new Scanner(System.in);

            int totalAlunos = 0;
            int aprovados = 0;
            int reprovados = 0;
            int exame = 0;
            double somaMedias = 0;

            String nomeMaiorMedia = "";
            String nomeMenorMedia = "";
            double maiorMedia = -1;
            double menorMedia = 11;

            String continuar;

            do {
                System.out.print("Digite o nome do aluno: ");
                String nome = entrada.nextLine();

                double nota1, nota2;

                do {
                    System.out.print("Digite a primeira nota (0.0 - 10.0): ");
                    nota1 = entrada.nextDouble();
                } while (nota1 < 0.0 || nota1 > 10.0);

                do {
                    System.out.print("Digite a segunda nota (0.0 - 10.0): ");
                    nota2 = entrada.nextDouble();
                } while (nota2 < 0.0 || nota2 > 10.0);

                entrada.nextLine();

                double media = (nota1 + nota2) / 2;
                somaMedias += media;
                totalAlunos++;

                System.out.printf("%s obteve média: %.2f%n", nome, media);

                if (media < 4.0) {
                    System.out.println("Situação: Reprovado");
                    reprovados++;
                } else if (media < 6.0) {
                    System.out.println("Situação: Exame");
                    exame++;
                } else {
                    System.out.println("Situação: Aprovado");
                    aprovados++;
                }

                if (media > maiorMedia) {
                    maiorMedia = media;
                    nomeMaiorMedia = nome;
                }

                if (media < menorMedia) {
                    menorMedia = media;
                    nomeMenorMedia = nome;
                }

                System.out.print("Deseja adicionar outro aluno? (s/n): ");
                continuar = entrada.nextLine().toLowerCase();

            } while (continuar.equals("s"));

            System.out.println("##  FICHA TÉCNICA  ##");
            System.out.println("Total de alunos: " + totalAlunos);
            System.out.println("Aprovados: " + aprovados);
            System.out.println("Reprovados: " + reprovados);
            System.out.println("Exame: " + exame);

            if (totalAlunos > 0) {
                double mediaClasse = somaMedias / totalAlunos;
                System.out.printf("Média da classe: %.2f%n", mediaClasse);
                System.out.printf("Aluno com MAIOR média: %s (%.2f)%n", nomeMaiorMedia, maiorMedia);
                System.out.printf("Aluno com MENOR média: %s (%.2f)%n", nomeMenorMedia, menorMedia);
            }


        }
    }

