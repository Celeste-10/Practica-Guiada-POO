package modelos;

public class Pedido {
    Cliente cliente;
    String producto;
    int cantidad;

    public Pedido(Cliente cliente, String producto, int cantidad){
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public void confirmarYMostrar(){
        System.out.println("Pedido procesado correctamente");
        System.out.println("Detalle: " + cliente.nombre + " compró " + cantidad + " unidad(es) de " + producto);
        System.out.println("---------------------------------------------\n");
    }
}
