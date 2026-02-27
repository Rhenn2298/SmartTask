package com.smarttask.smarttask;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
/**
 * Clase encargada de gestionar las tareas del sistema.
 * Implementa la interfaz Accionable
 * Permite agregar, listar, completar y eliminar tareas.
 */
public class GestorTareas implements Accionable {
    /**
     * Coleccion que almacena las tareas utilizando su ID como clave.
     */
    public final Map<Integer, Tarea> tareas = new HashMap<>();
/**
     * Constructor que inicializa el gestor y crea tareas de prueba.
     */
    public GestorTareas() {
        TareaUrgente tareaEstudiante = new TareaUrgente("Asistir a clases", "estudiante");
        tareas.put(tareaEstudiante.getId_tarea(), tareaEstudiante);
        TareaUrgente tareaTrabajador = new TareaUrgente("Preparar Clase", "trabajador");
        tareas.put(tareaTrabajador.getId_tarea(), tareaTrabajador);
    }
/**
 * {@inheritDoc}
 */
    @Override
    public void agregarTarea(String nombre, String urgente, String rol) {
        if (urgente.equalsIgnoreCase("si")) {
            TareaUrgente tUrgente = new TareaUrgente(nombre, rol);
            tareas.put(tUrgente.getId_tarea(), tUrgente);
        } else if (urgente.equalsIgnoreCase("no")) {
            TareaNormal tNormal = new TareaNormal(nombre, rol);
            tareas.put(tNormal.getId_tarea(), tNormal);
        } else {
            System.out.println("error en eleccion...");
        }
    }
/**
 * {@inheritDoc}
 */
    @Override
    public void listarTarea(String rol, Scanner sc) {
        if (tareas.isEmpty()) {
            System.out.println("No hay Tareas registradas");
            return;
        }
        System.out.println("Listado de tareas del " + rol);
        for (Tarea tarea : tareas.values()) {
            if (tarea.getRol().equals(rol)) {
                System.out.println(tarea);
            }
        }
        obtenerId(rol, sc);
    }
/**
 * {@inheritDoc}
 */
    @Override
    public void completarTarea(int id) {
        if (tareas.containsKey(id)) {
            Tarea tarea = tareas.get(id);
            if (tarea.isCompletado()) {
                System.out.println("La tarea ya se encuentra completada");
            } else {
                tareas.get(id).setCompletado(true);
                System.out.println("Tarea completada");
            }
        }
    }
/**
 * {@inheritDoc}
 */
    @Override
    public void eliminarTarea(int id) {
        if (tareas.containsKey(id)) {
            tareas.remove(id);
            System.out.println("Tarea eliminada");
        }
    }
/**
 * Permite al usuario seleccionar una tarea por su id y validar si existe para luego utilizarla een otras funciones 
 * @param  rol : Rol utilizado para filtrar las misiones
 * @param sc : utilizado para leer opciones del usuario
 */
    public void obtenerId (String rol, Scanner sc) {
        String editarTarea;
        do {
            System.out.println("Deseas seleccionar una Tarea? (si/no)");
            editarTarea = sc.nextLine();
            if (!editarTarea.equalsIgnoreCase("si") && !editarTarea.equalsIgnoreCase("no")) {
                System.out.println("ingresa una respuesta valida (si/no)");
            }
        } while (!editarTarea.equalsIgnoreCase("si") && !editarTarea.equalsIgnoreCase("no"));
        if (editarTarea.equalsIgnoreCase("no")) {
            return;
        } else {
            System.out.println("Ingresa el ID de la tarea:");
            try {
                int id = Integer.parseInt(sc.nextLine());
                if (tareas.containsKey(id)) {
                    System.out.println("Tarea: " + tareas.get(id).getNombre());
                    opcionesTarea(id, rol, sc);
                } else {
                    System.out.println("Id no existe");
                }
            } catch (NumberFormatException e) {
                System.out.println("Se esperaba un numero como respuesta (1-2)");
            }
        }
    }
/**
 * Permite seleccionar una opcion de edicion de la tarea obtenida de obtenerId
 * y las opciones corresponden a los metodos de completar e eliminar tarea
 * @param id : id recibido de la tarea seleccionada
 * @param rol : rol correspondiente al flujo instanciado
 * @param sc : Scanner para leer opciones ingresadas
 */
    private void opcionesTarea(int id, String rol, Scanner sc) {
        boolean opcionValida = false;
        while (!opcionValida) {
            try {
                System.out.println("1.Marcar como Completada\n"
                        + "2.Eliminar Tarea\n"
                        + "Ingresa una opcion:");
                int opcionEditar = Integer.parseInt(sc.nextLine());

                switch (opcionEditar) {
                    case 1:
                        completarTarea(id);
                        listarTarea(rol, sc);
                        opcionValida = true;
                        break;
                    case 2:
                        eliminarTarea(id);
                        listarTarea(rol, sc);
                        opcionValida = true;
                        break;
                    default:
                        System.out.println("Opcion incorrecta (1-2)");
                }
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar una opcion valida: (1-2)");
            }
        }
    }
}
