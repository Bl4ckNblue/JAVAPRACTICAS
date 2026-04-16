/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author UPDTE
 */

public class Empleado {
    private String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
 
}

class Departamento {
    private String nombreDep;
    private List<Empleado>empleados;

    public Departamento(String nombreDep) {
        this.nombreDep = nombreDep;
        this.empleados = new ArrayList<>();
    }
     
    public void agregarEmpleado (Empleado emp){
        this.empleados.add(emp);
    }
    
    public void mostrarInfo ( ){
        System.out.println("Departamento: " + nombreDep + " -> " + empleados.toString());
    }
}
