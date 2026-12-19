Latihan Pertemuan 11: Exception Handling

Soal 1 — Tebak Output (try, catch, finally)
Kode Program :

Jawabannya :
```
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```
Outputnya :
```
A
C
D
E
```
Penjelasannya : 
Huruf B tidak ikut tercetak karena terjadi error pada angka[3]. Array tersebut hanya memiliki 3 indeks, yaitu 0, 1, dan 2. Ketika program mencoba mengakses indeks ke-3, terjadi ArrayIndexOutOfBoundsException. Akibatnya, program langsung berpindah ke bagian catch sehingga perintah untuk mencetak huruf B tidak dijalankan.
Akibatnya, program langsung berpindah ke bagian catch dan menjalankan perintah mencetak huruf C. Jadi, perintah mencetak huruf B tidak sempat dijalankan.

Soal 2 — Identifikasi Jenis Exception  1. int hasil = 15 / 0;
Jawabannya :
```
1. ArithmeticException
Terjadi karena program melakukan pembagian dengan angka 0, sedangkan pembagian bilangan bulat dengan 0 tidak diperbolehkan di Java.

2. NullPointerException
Terjadi karena variabel nama memiliki nilai null, tetapi program mencoba menggunakan method length() untuk menghitung panjang teks.

3. NumberFormatException
Terjadi karena program mencoba mengubah teks "sepuluh" menjadi tipe data integer, padahal teks tersebut bukan angka yang valid.

4. ArrayIndexOutOfBoundsException
Terjadi karena program mencoba mengakses indeks array yang tidak tersedia. Array tersebut hanya memiliki indeks 0 dan 1, tetapi program mencoba mengakses indeks 5.
```
Soal 3 — Cari dan Perbaiki Bug (Debugging)  ada 2 kesalahan di kode tersebut, yaitu :
1. Urutan catch yang salah
```
      } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
```
Penyebabnya : 
Pada kode awal, catch (Exception e) ditulis sebelum catch (InputMismatchException e). Hal ini menyebabkan kesalahan karena Exception merupakan induk dari    InputMismatchException, sehingga error tersebut sudah ditangkap oleh bagian catch (Exception e). Akibatnya, catch (InputMismatchException e) tidak dapat dijalankan. Solusinya adalah menempatkan catch (InputMismatchException e) terlebih dahulu, kemudian catch (Exception e).

2. Input yang salah tidak dibersihkan/dihapus.
Ketika pengguna memasukkan huruf atau teks, program akan mengalami error karena seharusnya menerima angka. Input yang salah tersebut masih tersimpan sehingga program akan terus membaca input yang sama. Solusinya adalah menambahkan sc.next() untuk membuang input yang salah agar pengguna bisa memasukkan angka kembali.

Kode setelah di perbaiki :
```
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.next();

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }
    }
}
```
Soal 4 — Penggunaan throw dan throws   
Kode Program :
```
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {

        try {
            tarikSaldo(50000, 100000);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```
Output jika berhasil:
```
Penarikan berhasil. Sisa saldo: 20000
```

output Ketika saldo tidak mencukupi:
```
Error: Saldo tidak mencukupi
```
Penjelasan :
Kode tersebut digunakan untuk melakukan proses penarikan saldo melalui method `tarikSaldo()`. Pada method tersebut terdapat `throws Exception` untuk memberi tahu bahwa method dapat 
menghasilkan error. Perintah `throw` digunakan untuk melempar error jika jumlah penarikan tidak valid atau saldo tidak mencukupi. Kemudian, `try-catch` digunakan untuk menangani 
error agar program tidak langsung berhenti. Pesan error ditampilkan menggunakan `e.getMessage()`.

5. Praktik Ngoding (Multi-catch + Loop + finally)
 Kode Program:
```
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                sc.next();

            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa membagi dengan 0!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
 ```

Output:
```
Masukkan bilangan a: 10
Masukkan bilangan b: 2
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```

```
Masukkan bilangan a: sepuluh
Input harus berupa angka!
--- Proses pengecekan selesai ---
```

```
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Tidak bisa membagi dengan 0!
--- Proses pengecekan selesai ---
```

Penjelasannya :
Program tersebut digunakan untuk melakukan pembagian dua bilangan yang dimasukkan oleh pengguna. Scanner digunakan untuk menerima input, sedangkan while(true) membuat program
terus mengulang sampai pembagian berhasil. Bagian try digunakan untuk menjalankan proses pembagian. Jika pengguna memasukkan input selain angka, error ditangani
menggunakan InputMismatchException.Jika bilangan pembagi bernilai 0, error ditangani menggunakan ArithmeticException. Perintah sc.next() digunakan untuk membuang 
input yang salah agar program bisa menerima input baru. Kemudian, finally digunakan untuk menampilkan pesan bahwa proses pengecekan telah selesai. Jika pembagian berhasil, 
break digunakan untuk menghentikan perulangan.



