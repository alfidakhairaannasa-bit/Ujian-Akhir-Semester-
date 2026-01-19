public class SoalUAS4 {

    public static void main(String[] args) {
        int n = 5;
        int i, j;

        // Lengkapi kode berikut :
        // Loop luar untuk mengatur baris
        for (i = 0; i < n; i++) {
            // Loop dalam untuk mengatur angka yang dicetak di setiap baris
            for (j = 0; j <= i; j++) {
                System.out.print(j);
            }
            // Pindah ke baris baru setelah angka di satu baris selesai dicetak
            System.out.println();
        }
    }
}