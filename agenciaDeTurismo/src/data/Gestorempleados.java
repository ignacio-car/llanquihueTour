package data;

import model.Direccion;
import model.Empleado;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;


public class Gestorempleados {

    public ArrayList<Empleado> cargarEmpleados(String rutaArchivo) {
        ArrayList<Empleado> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {

                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(",");

                if (partes.length == 10) {
                    try {

                        Direccion direccion = new Direccion(
                                partes[4].trim(),
                                Integer.parseInt(partes[5].trim()),
                                partes[6].trim(),
                                partes[7].trim()
                        );

                        Empleado empleado = new Empleado(
                                partes[0].trim(),
                                partes[1].trim(),
                                partes[2].trim(),
                                Integer.parseInt(partes[3].trim()),
                                direccion,
                                partes[8].trim(),
                                Integer.parseInt(partes[9].trim())
                        );

                        lista.add(empleado);
                    } catch (NumberFormatException e) {

                        System.out.println("Error de formato numerico" + e.getMessage());
                    }
                } else {
                    System.out.println("Error de lectura de linea (no tiene 10 campos): " + linea);
                }
            }


        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }

        return lista;
    }
}

