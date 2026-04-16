/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author UPDTE
 */
public class Sem4 {
    public static void main(String[] args) {
        Casa ocasa = new Casa ("Av. Central 123");
        ocasa.crearhabitaciones("Sala");
        ocasa.crearhabitaciones("Dormitorio");
        ocasa.mostrarhabitaciones();
        
        Empleado emp1 = new Empleado("Luis");
        Departamento dpt1 = new Departamento("Ventas");
        dpt1.agregarEmpleado(emp1);
        dpt1.mostrarInfo();
        
        
        
        
    }
}
