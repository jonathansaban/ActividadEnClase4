
import java.util.Objects;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author jotajota
 */
public class Estudiante implements Comparable<Estudiante>{
    private String carnet;
    private String nombre;
    private int edad;

    public Estudiante(String carnet, String nombre, int edad) {
        this.carnet = carnet;
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Estudiante)) return false;
        Estudiante e = (Estudiante) obj;
        return carnet.equals(e.carnet) && nombre.equals(e.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(carnet, nombre);
    }

    @Override
    public int compareTo(Estudiante o) {
        return this.nombre.compareToIgnoreCase(o.nombre);
    }

    @Override
    public String toString() {
        return carnet + " - " + nombre + " - " + edad + " anios";
    }
}
