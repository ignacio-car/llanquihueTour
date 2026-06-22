package ui;

import data.Gestorempleados;
import model.Empleado;
import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Gestorempleados data = new Gestorempleados();
        ArrayList<Empleado> listaEmpleados = data.cargarEmpleados("resources/empleados.txt");

        Scanner scanner = new Scanner(System.in);
        int opcion = 0;


        do {

            System.out.println("    SISTEMA DE GESTIÓN: LLANQUIHUE TOUR ");
            System.out.println("========================================");
            System.out.println("1. Visualizar todos los empleados");
            System.out.println("2. Buscar empleados por Cargo/Especialidad");
            System.out.println("3. Ver total del personal");
            System.out.println("4. Salir del sistema");
            System.out.print("Seleccione una opcion (1-4): ");


            while (!scanner.hasNextInt()) {
                System.out.println(" Por favor, ingrese un numero valido.");
                System.out.print("Seleccione una opcion (1-4): ");
                scanner.next();
            }
            opcion = scanner.nextInt();
            scanner.nextLine();

            System.out.println("\n========================================");

            switch (opcion) {
                case 1:

                    if (listaEmpleados.isEmpty()) {
                        System.out.println("No existen datos de empleados registrados.");
                    } else {
                        System.out.println("LISTA COMPLETA DE EMPLEADOS:");
                        for (Empleado e : listaEmpleados) {
                            System.out.println(e);
                            System.out.println("----------------------------------------");
                        }
                    }
                    break;

                case 2:

                    System.out.print("Ingrese el cargo o especialidad a buscar (ej: Guia turistico, asesor de viajes, encargado de reservas): ");
                    String cargoBuscar = scanner.nextLine().trim();

                    System.out.println("\n RESULTADOS DE BÚSQUEDA:");
                    boolean encontrado = false;
                    for (Empleado e : listaEmpleados) {

                        if (e.getEspecialidad().equalsIgnoreCase(cargoBuscar)) {
                            System.out.println(e);
                            System.out.println("----------------------------------------");
                            encontrado = true;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("No se encontraron empleados con el cargo: '" + cargoBuscar + "'");
                    }
                    break;

                case 3:

                    System.out.println("ESTADISTICAS:");
                    System.out.println("Total de personal en la empresa: " + listaEmpleados.size() + " personas.");
                    break;

                case 4:
                    System.out.println("Cerrando sesion en Llanquihue Tour...");
                    break;

                default:
                    System.out.println("Opción invalida. Intente un numero entre 1 y 4.");
            }



        } while (opcion != 4);

        scanner.close();
    }
}