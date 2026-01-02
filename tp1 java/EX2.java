public class EX2 {
    public static void main(String[] args) {
        int somme;
        int x;

        x = 1;      
        somme = 0;   

        while (x <= 10) {   
            somme += x;   
            x++;
        }

        System.out.println("la somme vaut : " + somme); 
    }
}
