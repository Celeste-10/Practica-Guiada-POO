package modelos;

public class Cliente {
    String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public void realizarPedido(Tienda tienda, String producto, int cantidad){
        System.out.printf("---" + nombre + " está solicitando "+ cantidad + " " + producto + "---");
        tienda.procesarPedido(this, producto, cantidad);
    }
}
