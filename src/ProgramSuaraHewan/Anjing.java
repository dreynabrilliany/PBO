package ProgramSuaraHewan;
public class Anjing extends Hewan {

    // Mengubah method suara dari superclass
    @Override
    public void suara() {
        System.out.println("Guk Guk");
        System.out.println("----------");
    }
}
