package ProgramSuaraHewan;
public class Kucing extends Hewan {

    // Mengubah method suara dari superclass
    @Override
    public void suara() {
        System.out.println("Miaw Miaw");
        System.out.println("----------");
    }
}
