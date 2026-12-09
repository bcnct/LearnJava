import java.util.Scanner;

public class Percobaan2 {

    // Fungsi untuk menghitung x pangkat y
    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            // Untuk setiap bilangan apapun yang dipangkat dengan 0, hasilnya menjadi 1
            return (1);
        } else {
            // Ketika fungsi berjalan, secara otomatis mengurangi nilai y untuk perhitungan
            // berikutnya
            // (x * y) * (y - 1) * (y - 2) * (y - 3) * ...
            return (x * hitungPangkat(x, y - 1));
        }
    }

    // Fungsi untuk menampilkan deret perkalian
    static int cetakPangkat(int x, int y) {
        if (y == 0) {
            System.out.print("1 = ");
            return 1;
        } else {
            System.out.print(x + "*");
            // Ketika fungsi berjalan, secara otomatis mengurangi nilai y untuk perhitungan
            // berikutnya
            // Sehingga yang tercetak adalah x*y*(y-1)*(y-2)*...*0 hingga y = 0
            return x * cetakPangkat(x, y - 1);
        }
    }

    // Fungsi untuk menghitung x pangkat y menggunakan perulangan
    // Hasil di-inisiasi dengan nilai dari x yang dikali dengan x sebanyak i kurang dari y
    static int hitungPangkatIteratif(int x, int y){
        int hasil = 1;
        // nilai dari Hasil adalah hasil * x * x * ...
        for (int i = 1; i <= y; i++) {
            hasil *= x;
        }
        return hasil;
    }

    // Fungsi untuk menerima input dan mencetak output dengan memanggil fungsi lain
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Bilangan yang dihitung: ");
        int bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        int pangkat = sc.nextInt();

        System.out.println("Hasil pangkat yang dihitung secara rekursif: "+ hitungPangkat(bilangan, pangkat));
        System.out.println("Hasil pangkat yang dihitung secara iteratif: " + hitungPangkatIteratif(bilangan, pangkat));
        System.out.print(cetakPangkat(bilangan, pangkat));
    }
}