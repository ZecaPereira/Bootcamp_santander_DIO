import java.util.Scanner;
public class exercicio1 {
  public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      System.out.print("Digite o ano de nascimento: ");
      int anoNascimento = scanner.nextInt();
      int idade = 2026 - anoNascimento;
      System.out.printf("A idade é: %d", idade);
      scanner.close();
  }
}
