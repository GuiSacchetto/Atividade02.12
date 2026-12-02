import java.util.Scanner;

public class Atv2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        String[] nomes = new String[3];
        int[] quantidades = new int[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Digite o nome do " + (i + 1) + "º produto: ");
            nomes[i] = teclado.next();

            System.out.print("Digite a quantidade: ");
            int qtd = teclado.nextInt();

            while (qtd < 0) {
                System.out.print("Quantidade inválida! Digite um valor maior ou igual a zero: ");
                qtd = teclado.nextInt();
            }
            quantidades[i] = qtd;
        }

        int totalUnidades = 0;
        int totalReposicao = 0;

        System.out.println("\n--- RELATÓRIO DE ESTOQUE ---");
        for (int i = 0; i < 3; i++) {
            totalUnidades = totalUnidades + quantidades[i]; //

            String situacao;
            if (quantidades[i] <= 2) {
                situacao = "Repor";
                totalReposicao++;
            } else {
                situacao = "Estoque OK";
            }

            System.out.println(nomes[i] + " | Qtd: " + quantidades[i] + " | Situação: " + situacao);
        }

        System.out.println("Total de unidades em estoque: " + totalUnidades);
        System.out.println("Produtos que precisam de reposição: " + totalReposicao);

        teclado.close();
    }
}
