package Bu_Pasha;

public class instrumentTest {
    public static void main(String[] args) {
      instrument gitar = new instrument("gitar", 150.00);
      gitar.display();
      instrument ukulele = new instrument("ukulele", 50.00);
      ukulele.display();
      instrument seruling = new instrument("seruling ", 35.00);
      seruling.display();

      instrument piano = new instrument();
      piano.setNama("piano");
      piano.setHarga(200);
      piano.display();
    }
}
