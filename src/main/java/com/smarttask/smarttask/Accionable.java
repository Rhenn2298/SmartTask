package com.smarttask.smarttask;

import java.util.Scanner;

/**
 * Interfaz de metodos utilizados por la Clase Tarea y sus subclases define las
 * funciones del gestor de Tareas
 */
public interface Accionable {

    /**
     * Agrega una Tarea al sistema
     *
     * @param nombre : Texto que describe la tarea a realizar
     * @param urgente : indica si una tarea es de clase Normal o Urgente
     * @param rol : describe si el usuario ingresa una opcion para estudiante o
     * trabajador
     */
    void agregarTarea(String nombre, String urgente, String rol);

    /**
     * Lista las tareas guardadas
     *
     * @param rol : filtra las tareas por tipo de usuario
     * @param sc : Utilizado por el metodo para leer opciones de sistema
     */
    void listarTarea(String rol, Scanner sc);

    /**
     * Marca tareas como completadas
     *
     * @param id : busca una tarea por Id para completarla
     */

    void completarTarea(int id);

    /**
     * Elimina tareas por Id
     *
     * @param id : busca una tarea por Id para eliminarla
     */
    void eliminarTarea(int id);
}
