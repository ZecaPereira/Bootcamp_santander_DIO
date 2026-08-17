import java.util.Scanner;

public class exercicio2 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Digite o Lado do Quadrado: ");
    int lado = scanner.nextInt();
    int area = lado * lado;
    System.out.printf("A área do quadrado é: %d", area);
    scanner.close();
  }
}
