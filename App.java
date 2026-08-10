import java.util.Scanner;

public class ConverteAscii {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uma palavra: ");
        String palavra = scanner.nextLine();

        System.out.print("Códigos ASCII: ");
        for (int i = 0; i < palavra.length(); i++) {
            int codigoAscii = (int) palavra.charAt(i);
            System.out.print(codigoAscii + " ");
        }

        scanner.close();
    }
}