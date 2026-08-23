import java.util.Scanner;
public class exercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num1 = scanner.nextInt();
        do {
            System.out.print("Digite um segundo numero: ");
            int num2 = scanner.nextInt();
            if (num2 > num1) {
                System.out.print("par ou impar? ");
                String resposta = scanner.next();
                if (resposta.equalsIgnoreCase("par")) {
                    for (int i = num1; i <= num2; i++) {
                        if (i % 2 == 0) {
                            System.out.println(i);
                        }
                        else {
                            continue;
                        }
                    }
                else if (resposta.equalsIgnoreCase("impar")) {
                    for (int i = num1; i <= num2; i++) {
                        if (i % 2 != 0) {
                            System.out.println(i);
                        }
                        else {
                            continue;
                        }
                    }
                }
                else {
                    System.out.println("Resposta inválida. Digite 'par' ou 'impar'.");
                }
            }
            else {
                System.out.println("O segundo número deve ser maior que o primeiro.");
            }
        }
    }
};
