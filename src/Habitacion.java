
import java.util.ArrayList;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author UPDTE
 */
public class Habitacion {
    private String nombre;

    public Habitacion(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
    
    
}

class Casa {
    private String direccion;
    private List<Habitacion> habitaciones;

    public Casa(String direccion) {
        this.direccion = direccion;
        habitaciones = new ArrayList<>();
    }
    
    public void crearhabitaciones(String nombrehabit){
        habitaciones.add(new Habitacion(nombrehabit));
    }
    
    public void mostrarhabitaciones() {
        int primero = 0;
        System.out.print("Casa en " + direccion + " tiene: [");
        for(Habitacion h: habitaciones){
            if (primero!=0) {
                System.out.print(", ");
            }
            System.out.print(h.getNombre());
            primero = 1;
        }
        System.out.println("]\n");
        
    }
    
}