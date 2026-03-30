/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana15;

/**
 *
 * @author pc
 */
import java.util.HashMap;
import java.util.Scanner;

public class Semana15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
             HashMap<String, String> contactos = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("1. Agregar contacto");
            System.out.println("2. Mostrar contactos");
            System.out.println("3. Buscar contacto");
            System.out.println("4. Eliminar contacto");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Ingrese el número: ");
                    String telefono = sc.nextLine();
                    contactos.put(nombre, telefono);
                    System.out.println("Contacto agregado.\n");
                    break;

                case 2:
                    if (contactos.isEmpty()) {
                        System.out.println("No hay contactos.\n");
                    } else {
                        System.out.println("Lista de contactos:");
                        for (String key : contactos.keySet()) {
                            System.out.println(key + ": " + contactos.get(key));
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el nombre a buscar: ");
                    String buscar = sc.nextLine();
                    if (contactos.containsKey(buscar)) {
                        System.out.println("Número: " + contactos.get(buscar) + "\n");
                    } else {
                        System.out.println("Contacto no encontrado.\n");
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el nombre a eliminar: ");
                    String eliminar = sc.nextLine();
                    if (contactos.containsKey(eliminar)) {
                        contactos.remove(eliminar);
                        System.out.println("Contacto eliminado.\n");
                    } else {
                        System.out.println("No existe ese contacto.\n");
                    }
                    break;

                case 5:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción inválida.\n");
            }

        } while (opcion != 5);

        sc.close();
    }
}
