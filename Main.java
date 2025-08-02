
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author jotajota
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         // Repositorio
        Repositorio<Estudiante> repo = new Repositorio<>();
        Estudiante e1 = new Estudiante("202001", "Carlos", 21);
        Estudiante e2 = new Estudiante("202002", "Ana", 20);
        Estudiante e3 = new Estudiante("202003", "Luis", 22);
        Estudiante e4 = new Estudiante("202004", "Beatriz", 19);
        Estudiante e5 = new Estudiante("202001", "Carlos", 21); // duplicado

        repo.agregar(e1);
        repo.agregar(e2);
        repo.agregar(e3);
        repo.agregar(e4);
        repo.agregar(e5); 

        System.out.println("=== Listado del Repositorio ===");
        for (Estudiante e : repo.listar()) {
            System.out.println(e);
        }

        // HashMap 
        Map<String, Estudiante> mapa = new HashMap<>();
        for (Estudiante e : repo.listar()) {
            mapa.put(e.getCarnet(), e); // El duplicado sobrescribe al anterior
        }

        String carnetBuscado = "202002";
        Estudiante encontrado = mapa.get(carnetBuscado);
        System.out.println("\n=== Busqueda por carnet ===");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado);
        } else {
            System.out.println("No existe");
        }

        // HashSet 
        Set<Estudiante> conjunto = new HashSet<>(repo.listar());
        System.out.println("\n=== Contenido unico con HashSet ===");
        System.out.println("total unicos: " + conjunto.size());
        for (Estudiante e : conjunto) {
            System.out.println(e);
        }

        // Ordenar por nombre 
        List<Estudiante> ordenPorNombre = new ArrayList<>(repo.listar());
        Collections.sort(ordenPorNombre);
        System.out.println("\n=== Ordenados por nombre (Comparable) ===");
        for (Estudiante e : ordenPorNombre) {
            System.out.println(e.getNombre());
        }

        // Ordenar por edad 
        List<Estudiante> ordenPorEdad = new ArrayList<>(repo.listar());
        ordenPorEdad.sort((a, b) -> Integer.compare(a.getEdad(), b.getEdad()));
        System.out.println("\n=== Ordenados por edad (Comparator) ===");
        for (Estudiante e : ordenPorEdad) {
            System.out.println(e.getNombre() + " x " + e.getEdad() + " anios");
        }

        // TreeMap
        TreeMap<String, Estudiante> tree = new TreeMap<>(mapa);
        System.out.println("\n=== Claves ordenadas (TreeMap.keySet()) ===");
        for (String clave : tree.keySet()) {
            System.out.println(clave);
        }

        System.out.println("\n=== Carnet → Nombre (TreeMap.entrySet()) ===");
        for (Map.Entry<String, Estudiante> entry : tree.entrySet()) {
            System.out.println(entry.getKey() + " x " + entry.getValue().getNombre());
        }
        
    }
    
}
