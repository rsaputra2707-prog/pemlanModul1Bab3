import java.util.Scanner;
public class overloading {
    public static void hitungLuas(int a, int b){
    int nilai = a*b;
    System.out.println("Maka hasil luas: " + nilai);
    }
    public static double hitungLuas(double value, double value2){
        double nilai = value * value2;
        return nilai;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai integer 1: ");
        int integer1 = input.nextInt();
        System.out.print("MAsukkan nilai integer 2: ");
        int integer2 = input.nextInt();
        hitungLuas(integer1, integer2);
        System.out.print("Masukkan nilai double 1:");
        double double1 = input.nextDouble();
        System.out.print("Masukkan nilai double 2:");
        double double2 = input.nextDouble();
        hitungLuas(integer1, integer2);
        System.out.println("Maka    Hasil   Luas " + hitungLuas(double1, double2));
    }
}
