package com.smarttask.smarttask;

/**
 * Clase abstracta que representa las Tareas a gestionar. Define los atributos
 * para las Tareas Normales y Urgentes. Sus atributos son ID, el cual se va
 * autoincrementando con el contador ID, Nombre el cual sera indicado por el
 * usuario y el rol el cual sera asignado segun las opciones del main. Las
 * tareas desde el inicio seran marcadas como no completadas
 *
 */
public abstract class Tarea {

    private static int contID = 0;
    private final int id_tarea;
    private final String nombre;
    private final String rol;
    private boolean completado;

    /**
     * Constructor de Tarea.
     *
     * @param nombre nombre de la tarea
     * @param rol rol del usuario
     */
    public Tarea(String nombre, String rol) {
        this.id_tarea = ++contID;
        this.nombre = nombre;
        this.rol = rol;
        this.completado = false;
    }

    public int getId_tarea() {
        return id_tarea;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRol() {
        return rol;
    }

    public boolean isCompletado() {
        return completado;
    }

    public void setCompletado(boolean completado) {
        this.completado = completado;
    }

}
