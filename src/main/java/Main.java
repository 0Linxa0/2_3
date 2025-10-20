import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner sk = new Scanner(System.in);
    System.out.println("Podaj liczbę a: ");
    int num1 = sk.nextInt();
    System.out.println("Podaj liczbę b: ");
    int num2 = sk.nextInt();
    int wynik = num1 + num2;
    System.out.println("Wynik dodawania to: " + wynik);
  }

}