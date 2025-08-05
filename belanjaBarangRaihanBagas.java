import java.util.Scanner;

public class belanjaBarangRaihanBagas {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("masukkan nama barang:");
    String nama = input.nextLine();
    System.out.println("masukkan harga barang: ");
    double harga = input.nextDouble();
    System.out.println("masukkan nama barang 2:");
    String nama2 = input.next();
    System.out.println("masukkan harga barang 2: ");
    double harga2 = input.nextDouble();
    System.out.println("==================");
    System.out.println("nama barang : "+nama ) ;
    System.out.println("harga barang : "+harga) ;
    System.out.println("nama barang 2:"+nama2);
    System.out.println("harga barang 2:"+harga2);

    }
}
