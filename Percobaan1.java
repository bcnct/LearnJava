import java.util.Scanner;
public class Percobaan1 {

    // Fungsi rekursif untuk menghitung faktorial menggunakan tipe kembalian 'int'
    // dan parameter 'int n' sesuai spesifikasi soal.
    // Keyword 'static' dipilih agar fungsi dapat dipanggil langsung di dalam method
    // 'main' tanpa perlu instansiasi objek.
    static int faktorialRekursif(int n) {
        // Base Case: Kondisi penghenti rekursi saat n mencapai 0 (karena 0! = 1).
        // Tanpa base case, fungsi akan memanggil dirinya tanpa batas
        // hingga terjadi StackOverflowError.
        if (n == 0) {
            return (1);
        } else {
            // Recursion Call: Memecah masalah n! menjadi n * (n-1)!
            // Mengurangi nilai parameter (n - 1) memastikan setiap pemanggilan
            // mendekati base case (n == 0).
            return (n * faktorialRekursif(n - 1));
        }
    }

    // Fungsi iteratif sebagai pembanding
    // Menggunakan perulangan mundur (decrement) dari n hingga 1 untuk
    // mengalikan setiap bilangan secara berurutan.
    static int faktorialIteratif(int n) {
        // Inisialisasi akumulator dengan 1 (identitas perkalian)
        int faktor = 1;
        // Loop berjalan selama i >= 1; jika n = 0, loop tidak dieksekusi dan langsung
        // mengembalikan 1
        for (int i = n; i >= 1; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai n: ");
        int n = input.nextInt();
        // Memanggil dan mencetak hasil kedua fungsi dengan argumen n adalah input
        System.out.println(faktorialRekursif(n));
        System.out.println(faktorialIteratif(n));
    }
}
