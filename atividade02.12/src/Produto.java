public class Produto {
    private String nome;
    private int quantidade;

    public Produto(String nome, int quantidade) {
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public boolean precisaReposicao() {
        return quantidade <= 2;
    }
}


-----------------------------------

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // Agora temos um único vetor que guarda objetos do tipo Produto
        Produto[] estoque = new Produto[3];

        // Cadastro
        for (int i = 0; i < estoque.length; i++) {
            System.out.print("Digite o nome do " + (i + 1) + "º produto: ");
            String nome = teclado.next();

            System.out.print("Digite a quantidade: ");
            int qtd = teclado.nextInt();

            while (qtd < 0) {
                System.out.print("Quantidade inválida! Digite novamente: ");
                qtd = teclado.nextInt();
            }

            // Cria o objeto Produto e guarda na posição 'i' do vetor
            estoque[i] = new Produto(nome, qtd);
        }

        // Relatório
        int totalUnidades = 0;
        int totalReposicao = 0;

        System.out.println("\n--- RELATÓRIO DE ESTOQUE ---");
        for (int i = 0; i < estoque.length; i++) {
            Produto p = estoque[i]; // Pega o produto da posição atual

            totalUnidades += p.getQuantidade();

            String situacao;
            // A própria classe Produto decide se precisa repor
            if (p.precisaReposicao()) {
                situacao = "Repor";
                totalReposicao++;
            } else {
                situacao = "Estoque OK";
            }

            System.out.println(p.getNome() + " | Qtd: " + p.getQuantidade() + " | Situação: " + situacao);
        }

        System.out.println("----------------------------");
        System.out.println("Total de unidades em estoque: " + totalUnidades);
        System.out.println("Produtos que precisam de reposição: " + totalReposicao);

        teclado.close();
    }
}