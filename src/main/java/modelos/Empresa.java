package modelos;

import java.util.ArrayList;
import java.util.List;

public class Empresa {
    String nombreEmpresa;
    List<Empleado> nomina;

    public Empresa(String nombre){
        this.nombreEmpresa = nombre;
        this.nomina = new ArrayList<>();
    }

    public void contratar(Empleado emp){
        nomina.add(emp);
    }

    public void calcularTotalNomina(){
        double total = 0;
        System.out.println("--- Reporte de Nómina para " + nombreEmpresa + " ---");
        for (Empleado emp : nomina) {
            double salarioTotal = emp.calcularSalarioTotal();
            total += salarioTotal;
            System.out.println("- " + emp.nombre + ": $" + salarioTotal + (emp.aplicaDescuento()? " (Aplica descuento)" : "(Sin descuento)"));
        }
        System.out.println("Total a pagar por empresa: $" + total);
        System.out.println("---------------------------------------------\n");
    }

    public void registrarEmpleados(){
        System.out.println("--- Registro de Empleados para " + nombreEmpresa + " ---");
        for (Empleado emp : nomina) {
            emp.mostrarInformacion();
        }
    }
}
