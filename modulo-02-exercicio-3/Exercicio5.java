import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int saldo = scanner.nextInt();
        int transacao = scanner.nextInt();
        scanner.close();
        if (saldo >= 0 && transacao <= saldo) {
            System.out.println("Transacao aprovada");
        } else if (saldo >= 0 && transacao > saldo) {
            System.out.println("Saldo insuficiente");
        } else {
            System.out.println("O saldo nao pode ser negativo");
        }
   }
}
