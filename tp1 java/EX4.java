import java.util.Scanner;

public class EX4 {
    public static void main(String[] args) {

        Scanner clavier = new Scanner(System.in);

        System.out.println("Entrez la 1ére valeur : ");
        int x = clavier.nextInt();

        System.out.print("Entrez la 2éme valeur : ");
        int y = clavier.nextInt();

        int max = Math.max(x, y);

        System.out.println("Le maximum est : " + max);
    }
}
