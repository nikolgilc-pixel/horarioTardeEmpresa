package co.edu.uniquindio.poo.app;

import co.edu.uniquindio.poo.model.Empleado;
import co.edu.uniquindio.poo.model.Empresa;

import javax.swing.*;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        String nombre = JOptionPane.showInputDialog(null, "Nombre de la" +
                " empresa");
        String horaTexto = JOptionPane.showInputDialog(null, "Ingrese la hora de entrada de la empresa. (HH:mm)");
        LocalTime horaEntradaEmpresa = LocalTime.parse(horaTexto);
        Empresa empresa = new Empresa(nombre);

        for (int i = 0; i < 3; i++) {

            String nombreEmpleado = JOptionPane.showInputDialog("Nombre del empleado " + (i + 1));
            String cedula = JOptionPane.showInputDialog("Cédula del empleado " + (i + 1));
            String entradaTexto = JOptionPane.showInputDialog("Hora de entrada (HH:mm)" + (i + 1));
            LocalTime horaEntrada = LocalTime.parse(entradaTexto);

            String salidaTexto = JOptionPane.showInputDialog("Hora de salida (HH:mm)" + (i + 1));
            LocalTime horaSalida = LocalTime.parse(salidaTexto);


            String empleado = empresa.registrarEmpleado(nombreEmpleado, cedula, horaEntrada, horaSalida);

        }
        String resultado = empresa.mostrarEmpleadosTarde(horaEntradaEmpresa);
        JOptionPane.showMessageDialog(null, resultado);

    }
}








