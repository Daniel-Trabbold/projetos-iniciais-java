public class CircuitoDigital {

    public static void main(String[] args){

        int a =0;
        int b = 0b1;
        int c = 0b1;

        int e1 = a & b;
        int e2 = a & c;
        int e3 = b & c;

        int ou = e2 | e3;
        int s = ~e1 | ou;

        System.out.println(s);

    }
}
