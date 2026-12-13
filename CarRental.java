import java.util.Scanner;
class CarRental {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int R1 = sc.nextInt();
        int N = sc.nextInt();
        int R2 = sc.nextInt();
        int X = sc.nextInt();

        int hours = (int)Math.ceil(X / 60.0);

        int total;

        if (hours <= N) {
            total = hours * R1;
        } else {
            total = (N * R1) + ((hours - N) * R2);
        }

        System.out.println(total);
    }
}
