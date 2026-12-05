import java.util.InputMismatchException;
import java.util.Scanner;

public class Questao04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[5];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = sc.nextInt();
        }

        System.out.print("Digite o índice que deseja acessar: ");
        try {
            int indice = sc.nextInt();
            System.out.println("Valor no índice " + indice + ": " + numeros[indice]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Índice inválido. Use um valor entre 0 e " + (numeros.length - 1) + ".");
        } catch (InputMismatchException e) {
            System.out.println("Entrada inválida. Digite um número inteiro.");
        } finally {
            sc.close();
        }
    }
}
