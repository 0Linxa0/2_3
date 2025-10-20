import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner sk = new Scanner(System.in);
    System.out.println("Podaj liczbę: ");
    int num1 = sk.nextInt();
    System.out.println("Podaj drugą liczbę: ");
    int num2 = sk.nextInt();
    int wynik = num1 + num2;
    System.out.println("Wynik dodawania to: " + wynik);
  }

}