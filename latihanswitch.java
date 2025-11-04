import java.util.Scanner;

public class latihanswitch {
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);

        System.out.println("Apakah anda manusia : ");
        String confirm = ns.nextLine();


        if (confirm.toLowerCase().equals("ya")) {
            System.out.println("Menu");
            System.out.println("1. Persegi");
            System.out.println("2. Persegi Panjang");
            System.out.println("3. Exit");
            System.out.print("Masukan pilihan Anda : ");
            int pilihan = ns.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("Menghitung luas Persegi");
                    int sisi, luasPersegi;
                    System.out.print("Masukkan sisi : ");
                    sisi = ns.nextInt();

                    luasPersegi = sisi * sisi;

                    if (luasPersegi > 1000 && luasPersegi < 2000) {
                        System.out.println("Luas persegi = " + luasPersegi + " Besar");
                    } else if (luasPersegi >= 500 && luasPersegi <= 1000) {
                        System.out.println("Luas persegi = " + luasPersegi + " Sedang");
                    } else if (luasPersegi < 500 && luasPersegi > 0) {
                        System.out.println("Luas persegi = " + luasPersegi + " Kecil");
                    } else if (luasPersegi < 0) {
                        System.out.println("ukuran tidak valid");
                    } else {
                        System.out.println(luasPersegi + " : Luas persegi Sangat besar");
                    }

                    break;
                case 2:
                    System.out.println("Menghitung persegi panjang");
                    int panjang, lebar, luasPersegiP;
                    System.out.print("Masukkan panjang : ");
                    panjang = ns.nextInt();
                    System.out.print("Masukkan lebar : ");
                    lebar = ns.nextInt();

                    luasPersegiP = panjang * lebar;

                    if (luasPersegiP > 1000 && luasPersegiP < 2000) {
                        System.out.println("Luas persegi = " + luasPersegiP + " Besar");
                    } else if (luasPersegiP >= 500 && luasPersegiP <= 1000) {
                        System.out.println("Luas persegi = " + luasPersegiP + " Sedang");
                    } else if (luasPersegiP < 500 && luasPersegiP > 0) {
                        System.out.println("Luas persegi = " + luasPersegiP + " Kecil");
                    } else if (luasPersegiP < 0) {
                        System.out.println("ukuran tidak valid");
                    } else {
                        System.out.println(luasPersegiP + " : Luas persegi panjang Sangat besar");
                    }
                    break;
                case 3:
                    break;
                default:
                    System.out.println( "Inputan salah");
                    break;
            }
        } else {
            System.out.println("Tidak ada akses");
        }

        ns.close();
    }
}