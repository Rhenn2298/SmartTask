package com.smarttask.smarttask;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class GestorTareasTest {

    private static GestorTareas gestion;
    //before all y metodo static para que todas las pruebas corran en la misma instancia map

    @BeforeAll
    static void setUp() {
        gestion = new GestorTareas();
    }
    // validar q se agrega una nueva tarea en el map

    @Test
    void testAgregarTarea() {
        String nombre = "Tarea Lenguaje";
        String urgente = "no";
        String rol = "estudiante";

        //GestorTareas gestion = new GestorTareas();
        int cantidadTareas = gestion.tareas.size();

        gestion.agregarTarea(nombre, urgente, rol);

        Assertions.assertEquals(cantidadTareas + 1, gestion.tareas.size());
    }
    //validar que se crea una tarea Urgente

    @Test
    void testAgregarTareaUrgente() {
        String nombre = "Evaluar Prueba Ciencias";
        String urgente = "si";
        String rol = "trabajador";

        gestion.agregarTarea(nombre, urgente, rol);
        //utilizacion de stream para validar q la tarea sea de clase T.Urgente y el nombre sea igual al de la prueba
        boolean tUrgente = gestion.tareas.values().stream().anyMatch(t -> t instanceof TareaUrgente && t.getNombre().equals(nombre));
        Assertions.assertTrue(tUrgente);
    }
    //validar el rol de una mision

    @Test
    void testAgregarTareaRolTrabajador() {
        String nombre = "Preparar Prueba Ciencias";
        String urgente = "si";
        String rol = "trabajador";

        gestion.agregarTarea(nombre, urgente, rol);
        long contadorTrabajador = gestion.tareas.values().stream()
                .filter(t -> t.getRol().equals("trabajador")).count();

        Assertions.assertEquals(2L, contadorTrabajador);
    }
    //comprobar q una mision se marque como copmpletada

    @Test
    void testCompletarTarea() {
        int tareaId = 1;
        gestion.completarTarea(tareaId);
        boolean completada = gestion.tareas.get(tareaId).isCompletado();

        Assertions.assertTrue(completada);
    }
    //validar eliminacion de una tarea
    @Test
    void testEliminarTarea() {
        int tareaId = 3;
        int tareasAntes = gestion.tareas.size();

        gestion.eliminarTarea(tareaId);

        Assertions.assertEquals(tareasAntes - 1, gestion.tareas.size());
        Assertions.assertFalse(gestion.tareas.containsKey(tareaId));
    }
    
    //validar q no se puedan realizar acciones a un id inexistente
    @Test
    void testNoEliminarNiCompletarIdInexistente() {
        int idInexistente = 9999;
        int cantidadAntes = gestion.tareas.size();

        gestion.completarTarea(idInexistente);
        gestion.eliminarTarea(idInexistente);

        Assertions.assertEquals(cantidadAntes, gestion.tareas.size());
    }
}
