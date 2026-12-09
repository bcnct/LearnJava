import java.util.Scanner;

public class Tugas1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n;
        // Melakukan perulangan jika n bernilai kurang dari 1
        do {
            System.out.print("Masukkan nilai N: ");
            n = input.nextInt();
            // Mencetak pesan jika n bernilai kurang dari 1
            if (n < 1) {
                System.out.println("Masukkan nilai N minimal 1!");
            }
        } while (n < 1);
        // Cetak bagian Rekursif secara berurutan
        System.out.println("Rekursif:");
        int rekursi = rekursif(n);
        System.out.println(" = " + rekursi);

        // Cetak bagian Iteratif secara berurutan
        System.out.println("Iteratif:");
        int iterasi = iteratif(n);
        System.out.println(" = " + iterasi);

        input.close();
    }

    // Fungsi rekursif dengan parameter n
    static int rekursif(int n) {
        // nilai dari sukuGanjil ke-n yang didapat dari 2 * n - 1
        // Sebagai contoh, untuk n = 7, suku ganjilnya adalah 2 * 7 - 1 = 14 - 1 = 13
        int sukuGanjil = 2 * n - 1;
        // Jika n bernilai sama dengan 1
        if (n == 1) {
            // Mencetak nilai dari sukuGanjil dan mengembalikan angka 1
            System.out.print(sukuGanjil);
            return 1;
        } // Jika n tidak bernilai sama dengan 1
        else {
            // nilai dari totalGanjil adalah fungsi rekursif dengan parameter n - 1
            // sehingga fungsi akan terus berjalan selama n tidak bernilai sama dengan 1
            int totalGanjil = rekursif(n - 1);
            // Kemudian mencetak " + " ditambah nilai dari sukuGanjil
            System.out.print(" + " + sukuGanjil);
            // Mencetak nilai dari sukuGanjil ditambah nilai dari totalGanjil
            return sukuGanjil + totalGanjil;
        }
    }

    static int iteratif(int n) {
        // Membuat variabel bernama totalGanjil untuk menyimpan penjumlahan bilangan
        // ganjil
        int totalGanjil = 0;
        // Membuat perulangan dengan nilai awal i sebanyak 1 hingga bernilai kurang dari
        // sama dengan n
        for (int i = 1; i <= n; i++) {
            // nilai dari sukuGanjil ke-n yang didapat dari 2 * i - 1
            // Sebagai contoh, untuk n = 7, suku ganjilnya adalah 2 * 7 - 1 = 13
            int ganjil = 2 * i - 1;
            // Mengakumulasikan nilai dari variabel ganjil ke dalam variabel totalGanjil
            // Sebagai contoh, totalGanjil = 13 + 11 + 9 + 7 + 5 + 3 + 1 = 49
            totalGanjil += ganjil;
            // Mencetak nilai dari variabel ganjil, sebagai contoh, untuk n = 7, maka ganjil
            // = 13
            System.out.print(ganjil);
            // Membuat validasi, jika i kurang dari n, mencetak " + " setelah mencetak
            // ganjil
            if (i < n) {
                System.out.print(" + ");
            }
        }
        return totalGanjil;
    }
}