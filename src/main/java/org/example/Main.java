package org.example;


import modelos.Cliente;
import modelos.Empleado;
import modelos.Empresa;
import modelos.Tienda;

import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Tienda tienda = new Tienda();
        Empresa empresa = new Empresa("Tech Solutions");
        System.out.println("--- Bienvenido a la tienda ---\n");

        String menu = "1. Realizar un pedido\n2. Registrar empleado y ver nomina\n3. Salir\nOpción:";
        String opcion = "0";
        do{
            opcion = JOptionPane.showInputDialog(null, menu);
            switch(opcion){
                case "1"->{
                    String nombre = JOptionPane.showInputDialog(null, "Nombre del cliente:");
                    String producto = JOptionPane.showInputDialog(null, "Producto a solicitar:");
                    String cantidadStr = JOptionPane.showInputDialog(null, "Cantidad a solicitar:");
                    int cantidad = Integer.parseInt(cantidadStr);
                    Cliente cliente = new Cliente(nombre);
                    cliente.realizarPedido(tienda, producto, cantidad);
                }
                case "2"->{
                    String nombre = JOptionPane.showInputDialog(null, "Nombre del empleado: ");
                    String salario = JOptionPane.showInputDialog(null, "Salario del empleado: ");
                    Empleado empleado = new Empleado(nombre, Double.parseDouble(salario));
                    empresa.contratar(empleado);
                    empresa.calcularTotalNomina();
                }
                case "3"->{
                    JOptionPane.showMessageDialog(null, "Saliendo");
                }
                default->{
                    JOptionPane.showMessageDialog(null, "Opción no válida");
                }

            }

        }while(!opcion.equals("3"));

    }
}