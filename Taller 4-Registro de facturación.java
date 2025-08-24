// Autor: Vinicio Bombón
// Taller 4: Registro de facturación.

import javax.swing.*;
import java.io.*;
import java.util.*;

class Factura {
    String numero;
    String cliente;
    String fecha;
    String detalle;
    int cantidad;
    double precioUnitario;

    public Factura(String numero, String cliente, String fecha, String detalle, int cantidad, double precioUnitario) {
        this.numero = numero;
        this.cliente = cliente;
        this.fecha = fecha;
        this.detalle = detalle;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public double getTotal() {
        return cantidad * precioUnitario;
    }

    @Override
    public String toString() {
        return "Factura N°: " + numero + "\nCliente: " + cliente + "\nFecha: " + fecha +
               "\nDetalle: " + detalle + "\nCantidad: " + cantidad +
               "\nPrecio Unitario: $" + precioUnitario + "\nTotal: $" + getTotal();
    }
}

public class SistemaFacturas {
    static ArrayList<Factura> facturas = new ArrayList<>();

    public static void main(String[] args) {
        int opcion;
        do {
            String menu = "1. Registrar factura\n2. Consultar factura\n3. Guardar facturas en archivo\n4. Salir";
            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (opcion) {
                case 1:
                    registrarFactura();
                    break;
                case 2:
                    consultarFactura();
                    break;
                case 3:
                    guardarEnArchivo();
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        } while (opcion != 4);
    }

    static void registrarFactura() {
        String numero = JOptionPane.showInputDialog("Número de factura:");
        String cliente = JOptionPane.showInputDialog("Nombre del cliente:");
        String fecha = JOptionPane.showInputDialog("Fecha (dd/mm/aaaa):");
        String detalle = JOptionPane.showInputDialog("Detalle del producto/servicio:");
        int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cantidad:"));
        double precio = Double.parseDouble(JOptionPane.showInputDialog("Precio unitario:"));

        Factura f = new Factura(numero, cliente, fecha, detalle, cantidad, precio);
        facturas.add(f);
        JOptionPane.showMessageDialog(null, "Factura registrada con éxito");
    }

    static void consultarFactura() {
        String numero = JOptionPane.showInputDialog("Ingrese el número de factura a consultar:");
        for (Factura f : facturas) {
            if (f.numero.equals(numero)) {
                JOptionPane.showMessageDialog(null, f.toString());
                return;
            }
        }
        JOptionPane.showMessageDialog(null, "Factura no se encuentra registrada");
    }

    static void guardarEnArchivo() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("facturas.txt"))) {
            for (Factura f : facturas) {
                pw.println("Factura N°: " + f.numero + ", Cliente: " + f.cliente + ", Total: $" + f.getTotal());
            }
            JOptionPane.showMessageDialog(null, "Facturas guardadas en facturas.txt");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar el archivo");
        }
    }
}