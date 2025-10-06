package fruteria;

import java.util.*;

public class Main {
    public static final int minMenu = 1;
    public static final int maxMenu = 5;


    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int menu = 0;
        GestionarFruteria gestion = new GestionarFruteria();


        System.out.println("Bienvenido a Fruteria Bonana!\n");

        do {
            System.out.println("Elige una opcion:");
            System.out.println("1.Añadir Fruta.");
            System.out.println("2.Listar frutas.");
            System.out.println("3.Exportar frutas a TXT.");
            System.out.println("4.Importar desde TXT.");
            System.out.println("5.Salir.");
            if (scn.hasNextInt()) {
                menu = scn.nextInt();
                scn.nextLine();


                switch (menu) {

                    case 1:
                        gestion.añadirFruta(scn);
                        System.out.println("\n");
                        break;
                    case 2:
                        gestion.listarFrutas();
                        System.out.println("\n");
                        break;
                    case 3:
                        gestion.exportarFrutas();
                        System.out.println("\n");
                        break;
                    case 4:
                        gestion.importarFrutas();
                        System.out.println("\n");
                        break;
                    case 5:
                        System.out.println("Chaooo Bye Bye Fruteiro cudeiro");
                        break;
                    default:
                        System.out.println("Opcion incorrecta, vuelve a introducirla otra vez");
                }
            } else {
                System.out.println("Opcion incorrecta, vuelve a introducirla otra vez");
                scn.next();
            }
        } while (menu != 5);






    }

}
