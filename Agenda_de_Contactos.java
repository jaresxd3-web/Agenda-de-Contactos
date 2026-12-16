
package proyectogithub;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

public class Agenda_de_Contactos {
    private static final String ARCHIVO = "Jubal.rcl";

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        do {
            System.out.println("\n--- AGENDA DE CONTACTOS ---");
            System.out.println("1. Registrar nuevo contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Modificar contacto");
            System.out.println("4. Borrar contacto");
            System.out.println("5. Mostrar todos los contactos");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");

            if (teclado.hasNextInt()) {
                opcion = teclado.nextInt();
                teclado.nextLine();
            } else {
                teclado.nextLine();
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    registrarContacto(teclado);
                    break;
                case 2:
                    buscarContacto(teclado);
                    break;
                case 3:
                    modificarContacto(teclado);
                    break;
                case 4:
                    borrarContacto(teclado);
                    break;
                case 5:
                    mostrarContactos();
                    break;
                case 6:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 6);

        teclado.close();
    }

    private static void registrarContacto(Scanner teclado) {
        System.out.print("Introduce el nombre: ");
        String nombre = teclado.nextLine();
        System.out.print("Introduce el teléfono: ");
        String telefono = teclado.nextLine();

        try (FileWriter fw = new FileWriter(ARCHIVO, true);
             PrintWriter pw = new PrintWriter(fw)) {
            pw.println(nombre + " | " + telefono);
            System.out.println("¡Contacto guardado con éxito!");
        } catch (IOException e) {
            System.out.println("Error al guardar el contacto: " + e.getMessage());
        }
    }

    private static void buscarContacto(Scanner teclado) {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            System.out.println("La agenda está vacía.");
            return;
        }

        System.out.print("Introduce el nombre a buscar: ");
        String nombreBuscar = teclado.nextLine().toLowerCase();
        boolean encontrado = false;

        try (Scanner lector = new Scanner(archivo)) {
            System.out.println("\n--- RESULTADOS DE BÚSQUEDA ---");
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                if (linea.toLowerCase().contains(nombreBuscar)) {
                    System.out.println(linea);
                    encontrado = true;
                }
            }
            if (!encontrado) {
                System.out.println("No se encontró ningún contacto que coincida.");
            }
        } catch (IOException e) {
            System.out.println("Error al leer la agenda: " + e.getMessage());
        }
    }

    private static void modificarContacto(Scanner teclado) {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            System.out.println("La agenda está vacía.");
            return;
        }

        System.out.print("Introduce el nombre exacto del contacto a modificar: ");
        String nombreModificar = teclado.nextLine();
        ArrayList<String> lineas = new ArrayList<>();
        boolean encontrado = false;

        try (Scanner lector = new Scanner(archivo)) {
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                String[] partes = linea.split(" \\| ");

                if (partes.length > 0 && partes[0].equalsIgnoreCase(nombreModificar)) {
                    System.out.println("Contacto encontrado actual: " + linea);
                    System.out.print("Introduce el nuevo nombre: ");
                    String nuevoNombre = teclado.nextLine();
                    System.out.print("Introduce el nuevo teléfono: ");
                    String nuevoTelefono = teclado.nextLine();

                    lineas.add(nuevoNombre + " | " + nuevoTelefono);
                    encontrado = true;
                } else {
                    lineas.add(linea);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return;
        }

        if (encontrado) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO, false))) {
                for (String l : lineas) {
                    pw.println(l);
                }
                System.out.println("¡Contacto modificado con éxito!");
            } catch (IOException e) {
                System.out.println("Error al actualizar el archivo: " + e.getMessage());
            }
        } else {
            System.out.println("No se encontró ningún contacto con ese nombre.");
        }
    }

    private static void borrarContacto(Scanner teclado) {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            System.out.println("La agenda está vacía.");
            return;
        }

        System.out.print("Introduce el nombre exacto del contacto a borrar: ");
        String nombreBorrar = teclado.nextLine();
        ArrayList<String> lineas = new ArrayList<>();
        boolean encontrado = false;

        try (Scanner lector = new Scanner(archivo)) {
            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                String[] partes = linea.split(" \\| ");

                if (partes.length > 0 && partes[0].equalsIgnoreCase(nombreBorrar)) {
                    encontrado = true;
                    System.out.println("Eliminando: " + linea);
                } else {
                    lineas.add(linea);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return;
        }

        if (encontrado) {
            try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO, false))) {
                for (String l : lineas) {
                    pw.println(l);
                }
                System.out.println("¡Contacto borrado con éxito!");
            } catch (IOException e) {
                System.out.println("Error al actualizar el archivo: " + e.getMessage());
            }
        } else {
            System.out.println("No se encontró ningún contacto con ese nombre.");
        }
    }

    private static void mostrarContactos() {
        File archivo = new File(ARCHIVO);
        if (!archivo.exists()) {
            System.out.println("La agenda está vacía (no hay archivo creado aún).");
            return;
        }

        System.out.println("--- LISTA DE CONTACTOS ---");
        try (Scanner lector = new Scanner(archivo)) {
            while (lector.hasNextLine()) {
                System.out.println(lector.nextLine());
            }
        } catch (IOException e) {
            System.out.println("Error al leer la agenda: " + e.getMessage());
        }
        System.out.println("--------------------------");
    }
}
