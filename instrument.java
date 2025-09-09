package Bu_Pasha;

public class instrument {
    String nama;
    double harga;

    public instrument(String name, double harga) { //constructor
        this.nama = nama;
        this.harga = harga;
    }

    public void display(){
        System.out.println("Nama instrumen: "+ nama);
        System.out.println("Harga instrumen: "+ harga);
    }
}
