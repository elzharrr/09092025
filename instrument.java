package Bu_Pasha;

public class instrument {
    private String nama;
    private double harga;

    public instrument() { //constructor
        nama = "Gitar";
        harga = 3000;
    }

    //constracktor parameter
    public instrument(String n, double h) {
        nama = n;
        harga = h;
    }

    //getter
    public String getNama(){
        return nama;
    }
    public double getHarga(){
        return harga;
    }

    //setter
    public void setNama(String n){
        nama = n;
    }
    public void setHarga(double h){
        harga = h;
    }

    public void display(){
        System.out.println("Nama instrumen: "+ nama);
        System.out.println("Harga instrumen: "+ harga);
    }
}
