import java.util.Scanner;

public class Conversão_tempo {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int horas = n / ((int) 3600);
        int minutos = (n - (horas * 3600) ) / 60;
        int segundos = (n - (horas*3600) - (minutos*60) );

        System.out.printf("%02d : %02d : %02d",horas,minutos,segundos);

    }
}
