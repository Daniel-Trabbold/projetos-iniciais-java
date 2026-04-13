import java.util.Scanner;

public class Limitar_bits {

    public static int limitar_bits(int n,int bits){
        return n & ((1 << bits) -1);
    }

    public static void main(String[] args) {
        System.out.println("Digite o número: ");
        Scanner sc = new Scanner(System.in);
        int numero = sc.nextInt();
        sc.close();
        numero = limitar_bits(numero,5) ;

        System.out.println(numero);

    }
}