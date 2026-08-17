import java.util.Scanner;
public class exercicio4 {
  public static void main(String[] args)  {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Digite a data de nascimento 1:  ");
    int data1 = scanner.nextInt();
    System.out.println("Digite a data de nascimento 2:  ");
    int data2 = scanner.nextInt();

    if (data1 > data2) {
      int diff = ((2026-data1)-(2026-data2));
      System.out.println("A diferença é de: %d" + diff);
    } 
    else if (data1 < data2) {
      System.out.println("A data 2 é maior que a data 1");
      int diff = ((2026-data2)-(2026-data1));
      System.out.println("A diferença é de: %d" + diff);
    } 
    else {
      System.out.println("Mesma Idade");
    }
  }
}