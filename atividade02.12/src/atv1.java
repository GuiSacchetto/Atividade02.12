import java.util.Scanner;

public class atv1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Digite o nome do produto: ");
        String nome = teclado.next(); // Lê uma palavra

        System.out.print("Digite a quantidade em estoque: ");
        int quantidade = teclado.nextInt(); // Lê um número inteiro

        // Regra: de 0 a 2 -> Repor | 3 ou mais -> Estoque OK
        if (quantidade <= 2) {
            System.out.println("Produto: " + nome + " - Situação: Repor");
        } else {
            System.out.println("Produto: " + nome + " - Situação: Estoque OK");
        }

        teclado.close();
    }
}
