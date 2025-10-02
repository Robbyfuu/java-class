//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

package producto;

public class Main {
    public static void main(String[] args) {
        producto prod1 = new producto("Arroz", 50.0, 10);
        producto prod2 = new producto("Fideo", 30.0, 0);
        System.out.println(prod1);
        System.out.println(prod2);
        System.out.println("prod1 tiene stock? " + prod1.tieneStock());
        System.out.println("prod2 tiene stock? " + prod2.tieneStock());
        prod1.aplicarDescuento(10);
        prod2.aplicarDescuento(20);
        System.out.println("Después de aplicar descuento:");
        System.out.println(prod1);
        System.out.println(prod2);
    }
}