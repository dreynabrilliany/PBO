public class Main {
    public static void main(String[] args) {

        Manager manager = new Manager("Audryna", 7000000);
        Programmer programmer = new Programmer("Nisa", 6000000);
        Designer designer = new Designer("Elsa", 5000000);

        System.out.println("=== DATA MANAGER ===");
        manager.tampilkanData();
        manager.bekerja();

        System.out.println();

        System.out.println("=== DATA PROGRAMMER ===");
        programmer.tampilkanData();
        programmer.bekerja();

        System.out.println();

        System.out.println("=== DATA DESIGNER ===");
        designer.tampilkanData();
        designer.bekerja();
    }
}