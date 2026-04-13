import java.util.Scanner;

public class Bhaskara {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a:");
        double a = sc.nextDouble();
        System.out.println("Digite b:");
        double b = sc.nextDouble();
        System.out.println("Digite c:");
        double c = sc.nextDouble();

        double delta = (b*b - 4*a*c);

        if (delta<0 || a==0 ){
            System.out.println("Não tem raízes.");
            System.exit(0);
        } else if (delta==0){
            double raiz = (-1)*b / (2*a);
            System.out.println("Possui raíz única: "+raiz);
            System.exit(0);
        } else {
            double raiz1 = ((-1)*b + Math.sqrt(delta))/(2*a);
            double raiz2 = ((-1)*b - Math.sqrt(delta))/(2*a);
            System.out.println("Possui 2 raízes: "+"\n"+raiz1+"\n"+raiz2);
        }


    }
}
