package modelos;

public class Empleado {
    String nombre;
    double salario;

    public Empleado (String nombre, double salario){
        this.nombre = nombre;
        this.salario = salario;
    }

    public void mostrarInformacion(){
        System.out.println("Empleado: " + nombre);
        System.out.println("Salario: $" + salario);
        System.out.println("---------------------------------------------\n");
    }

    public double calcularSalario(){
        return salario * 0.10;
    }

    public double calcularSalarioTotal(){
        return salario + calcularSalario();
    }

    public boolean aplicaDescuento(){
        return salario > 400;
    }
}
