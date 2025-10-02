package producto;

public class producto {
    private String nombre;
    private double precio;
    private int stock;

    public producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public boolean tieneStock() {
        return stock > 0;
    }

    public void aplicarDescuento ( double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            precio = precio - (precio * porcentaje / 100);
        }
    }


    @Override
    public String toString() {
        return "producto.producto{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", stock=" + stock +
                '}';
    }

}
