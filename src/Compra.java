import java.util.ArrayList;
import java.util.List;

class Compra {
    private int id;
    private Cliente cliente;
    private List<LineaCompra> lineas = new ArrayList<>();

    public Compra(int id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
    }

    public void agregarLinea(Producto producto, int cantidad) {
        lineas.add(new LineaCompra(producto, cantidad));
        producto.reducirStock(cantidad);
    }

    public double getTotal() {
        return lineas.stream().mapToDouble(LineaCompra::getSubtotal).sum();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Compra #" + id + " de " + cliente.getNombre() + "\n");
        for (LineaCompra l : lineas) {
            sb.append("  - ").append(l.toString()).append("\n");
        }
        sb.append("Total: $").append(getTotal());
        return sb.toString();
    }
}