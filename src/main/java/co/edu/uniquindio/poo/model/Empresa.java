package co.edu.uniquindio.poo.model;

import java.time.LocalTime;
import java.util.ArrayList;

public class Empresa {
    private String nombre;
    private ArrayList<Empleado> listaEmpleados;

    public Empresa(String nombre) {
        this.nombre = nombre;
        listaEmpleados = new ArrayList<>();

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Empleado> getListaEmpleados() {
        return listaEmpleados;
    }

    public void setListaEmpleados(ArrayList<Empleado> listaEmpleados) {
        this.listaEmpleados = listaEmpleados;
    }

    @Override
    public String toString() {
        return "Empresa{" +
                "nombre='" + nombre + '\'' +
                ", listaEmpleados=" + listaEmpleados +
                '}';
    }


    //CRUD EMPLEADO
    public String registrarEmpleado(String nombre, String cedula, LocalTime horaEntrada, LocalTime horaSalida){
        String resultado= "";
        //1. Verificcar si el empleado esta registrado:
        Empleado empleadoeEncontrado =buscarEmpleado(cedula);
        if (empleadoeEncontrado != null){
            resultado = "El empleado no se puede resgistrar, ya se encuentra en la base de"
                    + "datos";
        } else{
            Empleado empleado= new Empleado( nombre,  cedula,  horaEntrada,
                    horaSalida);
            listaEmpleados.add(empleado);
            resultado= "El empleado se ha registrado exitosamente";

        }

        return resultado;

    }

    private Empleado  buscarEmpleado (String cedula) {
        Empleado resultado= null;

        for (Empleado empleadoNuevo : listaEmpleados){
            if(empleadoNuevo.getCedula().equals(cedula)){
                resultado = empleadoNuevo;
                return resultado;
            }
        }

        return resultado;
    }

    public String eliminarEmpleado(String cedula) {
        String resultado = "";

        Empleado empleadoN = buscarEmpleado(cedula);

        if(empleadoN != null) {
            listaEmpleados.remove(empleadoN);
            resultado = "Empleado eliminado";
        }else {
            resultado = "El empleado no puede ser eliminado, porque no existe";
        }

        return resultado;
    }
    public String actualizarEmpleado(String nombre, String cedula, LocalTime horaEntrada, LocalTime horaSalida  ) {
        String resultado = "";

        Empleado empleadoNu = buscarEmpleado(cedula);

        if(empleadoNu != null) {

            empleadoNu.setNombre(nombre);
            empleadoNu.setCedula(cedula);
            empleadoNu.setHoraEntrada(horaEntrada);
            empleadoNu.setHoraSalida(horaSalida);

            resultado = "Empleado actualizado";
        }else {
            resultado = "El empleado no existe";
        }

        return resultado;

    }

    public  ArrayList <Empleado> consultarEmpleadoTarde ( LocalTime horaEntradaEmpresa) {
        ArrayList<Empleado> resultado = new ArrayList<>();
        for (int y = 0; y < listaEmpleados.size(); y++) {
            Empleado empleadoAux = listaEmpleados.get(y);
            if (empleadoAux.llegoTarde(horaEntradaEmpresa)) {
                resultado.add(empleadoAux);
            }
        }
        return resultado;
    }
    public String mostrarEmpleadosTarde(LocalTime horaEntradaEmpresa) {
        ArrayList<Empleado> listaTarde = consultarEmpleadoTarde(horaEntradaEmpresa);

        if (listaTarde.isEmpty()) {
            return "Ningún empleado llegó tarde";
        }

        String mensaje = "Empleados que llegaron tarde:\n";

        for (Empleado e : listaTarde) {
            mensaje += "Nombre: " + e.getNombre() +
                    " | Hora entrada: " + e.getHoraEntrada() + "\n";
        }

        return mensaje;
    }

}
