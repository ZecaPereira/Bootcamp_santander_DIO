import java.util.Scanner;
public class exercicio3 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Digite a base do retângulo: ");
    int base = scanner.nextInt();
    System.out.println("Digite a altura do retângulo: ");
    int altura = scanner.nextInt();
    int area = (base * altura)/2;
    System.out.printf("A área do triângulo é: %d", area);
    scanner.close();
  }
}