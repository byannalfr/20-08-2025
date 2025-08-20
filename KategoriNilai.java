import java.util.Scanner;

public class KategoriNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nilai : ");
        int Nilai = input.nextInt();

        if (Nilai>= 90 && Nilai <= 100) {
            System.out.println("Kategori : A+");
            System.out.println("Nilai Anda Sangat Baik");
        } else if (Nilai >= 80 && Nilai <= 89) {
            System.out.println("Kategori A-");
            System.out.println("Nilai Anda Baik");
        } else if (Nilai >= 70 && Nilai <= 79) {
            System.out.println("Kategori : B");
            System.out.println("Nilai Anda Cukup Baik");
        } else if (Nilai >= 60 && Nilai <= 69) {
            System.out.println("Kategori : C");
            System.out.println("Nilai Anda Kurang Baik");
        } else if (Nilai >= 50 && Nilai <= 59) {
            System.out.println("Kategori : D+");
            System.out.println("Nilai Anda Sangat Kurang");
        } else if (Nilai >= 40 && Nilai <= 49) {
            System.out.println("Kategori : D");
            System.out.println("Nilai Anda Buruk");
        } else if (Nilai >= 30 && Nilai <= 39) {
            System.out.println("Kategori : E");
            System.out.println("Nilai Anda Sangat Buriq");
        } else if (Nilai >= 20 && Nilai <= 29) {
            System.out.println("Kategori : E-");
            System.out.println("Nilai Anda Uwelek poll");
        } else if (Nilai >= 0 && Nilai <= 19) {
            System.out.println("Kategori : F");
            System.out.println("Nilai Anda Tidak Lulus");
        }
    }
}
