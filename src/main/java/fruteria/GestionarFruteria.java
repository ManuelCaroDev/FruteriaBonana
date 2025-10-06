package fruteria;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class GestionarFruteria {
    private static Path FICHERO_FRUTAS = Paths.get("data/frutas.txt");
    private List<Fruta> Frutas = new ArrayList<>();


    public void añadirFruta(Scanner scn) {
        int idFtr;
        String nombreFrt;
        double precioKg = 0;
        int stockKg = 0;
        boolean correcto = false;

        do {
            System.out.println("Introduzca el nombre de la fruta:");
            nombreFrt = scn.nextLine().trim();
            if (nombreFrt.length() < 2) {
                System.out.println("Nombre incorrecto!");
            } else {
                correcto = true;
            }
        } while (!correcto);

        correcto = false;
        do {
            System.out.println("Introduzca el precio por kg de la fruta  :");
            String precioKgStr = scn.nextLine().trim().replace(",", ".");
            try {
                precioKg = Double.parseDouble(precioKgStr);
                if (precioKg < 0) {
                    System.out.println("Precio incorrecto! (ejemplo: 1.8)");
                } else {
                    correcto = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Precio incorrecto, introduzca un numero!");
            }
        } while (!correcto);

        correcto = false;
        do {
            System.out.println("Introduzca Cantidad en KG:");
            String stockKgStr = scn.nextLine().trim();
            try {
                stockKg = Integer.parseInt(stockKgStr);
                if (stockKg < 0) {
                    System.out.println("Stock mal introducido!");
                } else {
                    correcto = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Stock incorrecto, introduzca un numero positivo!");
            }
        } while (!correcto);

        idFtr = Frutas.size() + 1;
        Frutas.add(new Fruta(idFtr, nombreFrt, precioKg, stockKg));
        System.out.println("Fruta añadida correctamente!");
    }
    public void listarFrutas() {
        if (Frutas.isEmpty()) {
            System.out.println("No existen frutas. Intenta añadir frutas.");
        } else {
            Frutas.forEach(fruta -> System.out.println(fruta));
        }
    }
    public void exportarFrutas() {
        try {
            File dir = new File("data");
            if (!dir.exists()) {
                dir.mkdirs();
            }

            try (BufferedWriter bw = Files.newBufferedWriter(FICHERO_FRUTAS, StandardCharsets.UTF_8)) {
                for (Fruta f : Frutas) {
                    bw.write(f.toString());
                    bw.newLine();
                }
                System.out.println("Frutas exportadas correctamente");
            }
        } catch (IOException e) {
            System.out.println("Error al exportar las frutas!");
        }
    }

    public void importarFrutas() {
        Frutas.clear();
        try (BufferedReader br = Files.newBufferedReader(FICHERO_FRUTAS, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] datos = line.split(";");
                if (datos.length == 4) {
                    int idFrt = Integer.parseInt(datos[0].trim());
                    String numbreFtr = datos[1].trim();
                    double precioKg = Double.parseDouble(datos[2].trim());
                    int stockKg = Integer.parseInt(datos[3].trim());
                    Frutas.add(new Fruta(idFrt, numbreFtr, precioKg, stockKg));
                }
            }
            System.out.println("Frutas importadas en memoria!");
        } catch (IOException e) {
            System.out.println("Error al importar frutas desde en memoria, no existen frutas");
        }
    }
}