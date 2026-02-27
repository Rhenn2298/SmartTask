package com.smarttask.smarttask;

import java.util.Scanner;
/**
 * Clase principal de la aplicación y punto de entrada del programa 
 * aca el usuario interactuara e ingresara los datos pedidos
 */
public class SmartTask {
    /**
 * Inicializa el Gestor de tareas y utiliza la clase Scanner
 * muestra el menmu inicial y asigna el rol de las instancias
 */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorTareas gestor = new GestorTareas();
        boolean salir = false;
        
        
        while (!salir) {
            System.out.println("Bienvenido a SmartTask\n"
                    + "Tu gestor de tareas confiable\n"
                    + "por favor ingresa tu rol de usuario:\n"
                    + "1.Estudiante\n"
                    + "2.Trabajador \n"
                    + "------------\n"
                    + "3.Salir");
            boolean opcionValida = false;
            while (!opcionValida) {                
                try {
                    int opcionMenu = Integer.parseInt(sc.nextLine());
                    
                    if (opcionMenu == 3) {
                        salir = true;
                        System.out.println("Saliendo de SmartTask");
                    } else {
                        menuInicial(opcionMenu, sc, gestor);
                    }
                    opcionValida = true;
                } catch (NumberFormatException e) {
                    System.out.println("Se esperaba un numero como respuesta");
                    System.out.println("Ingresa opcion valida (1-2-3)");
                }
            }
            
        }
    }
    /**
 * Muestra el menu interactivo y llama a los metodos dependiendo de las opciones seleccionadas anteriormente
 *
 * @param opcionMenuInicial corresponde a la opcion seleccionada en el menu principal
 * @param sc objeto Scanner para entrada de datos
 * @param gestor instancia del gestor de tareas
 */
    public static void menuInicial(int opcionMenuInicial, Scanner sc, GestorTareas gestor) {
        switch (opcionMenuInicial) {
            case 1:
                tareasEstudiante(sc, gestor);
                break;
            case 2:
                tareasTrabajador(sc, gestor);
                break;
            default:
                System.out.println("Ingresa una opcion valida (1 - 2 - 3)");
        }
    }
    /**
 * Muestra el menú de del estudiante.
 * @param sc Scanner para entrada de datos
 * @param gestor instancia del gestor de tareas
 */
    
    public static void tareasEstudiante(Scanner sc, GestorTareas gestor) {
        String rol = "estudiante";
        boolean menu = true;
        
        while (menu) {
            System.out.println("\nBuen día estudiante, ¿qué deseas realizar hoy?");
            System.out.println("1. Listar Tareas");
            System.out.println("2. Agregar nueva Tarea");
            System.out.println("3. Volver al menú principal");
            int opcionListas = Integer.parseInt(sc.nextLine());
            switch (opcionListas) {
                case 1:
                    gestor.listarTarea(rol, sc);
                    break;
                case 2:
                    datosAgregarTarea(sc, gestor, rol);
                    break;
                case 3:
                    menu = false;
                    break;
                default:
                    System.out.println("Opcion invalida (1-2-3)");
                    ;
            }
        }
        
    }
        /**
 * Muestra el menú de del trabajador.
 * @param sc Scanner para entrada de datos
 * @param gestor instancia del gestor de tareas
 */
    
    public static void tareasTrabajador(Scanner sc, GestorTareas gestor) {
        String rol = "trabajador";
        boolean menu = true;
        
        while (menu) {
            System.out.println("\nBuen día trabajador, ¿qué deseas realizar hoy?");
            System.out.println("1. Listar Tareas");
            System.out.println("2. Agregar nueva Tarea");
            System.out.println("3. Volver al menú principal");
            int opcionListas = Integer.parseInt(sc.nextLine());
            switch (opcionListas) {
                case 1:
                    gestor.listarTarea(rol, sc);
                    break;
                case 2:
                    datosAgregarTarea(sc, gestor, rol);
                    break;
                case 3:
                    menu = false;
                    break;
                default:
                    System.out.println("Opcion invalida (1-2-3)");
            }
        }
        
    }
    /**
 * Solicita los datos para crear una nueva tarea
 * @param sc objeto Scanner para entrada de datos
 * @param gestor instancia del gestor de tareas
 * @param rol rol correspondiente a la tarea instanciada
 */
    public static void datosAgregarTarea(Scanner sc, GestorTareas gestor, String rol) {
        String esUrgente;
        System.out.println("Ingresa el nombre de la nueva Tarea:");
        String nombreTarea = sc.nextLine();
        do {
            System.out.println("Quieres marcar esta tarea como urgente? (si / no)");
            esUrgente = sc.nextLine();
            if (!esUrgente.equalsIgnoreCase("si") && !esUrgente.equalsIgnoreCase("no")) {
                System.out.println("ingresa una respuesta valida (si/no)");
            }
        } while (!esUrgente.equalsIgnoreCase("si") && !esUrgente.equalsIgnoreCase("no"));
        gestor.agregarTarea(nombreTarea, esUrgente, rol);

    }
    
}
