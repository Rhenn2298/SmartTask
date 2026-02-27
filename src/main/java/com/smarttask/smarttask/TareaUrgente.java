package com.smarttask.smarttask;

public class TareaUrgente extends Tarea {

    /**
     * Represente una Tarea de tipo Urgente
     */
    public TareaUrgente(String nombre, String rol) {
        super(nombre, rol);
    }

    /**
     * Texto descriptivo de la clase Tarea
     *
     * @return devuelve el Id, Nombre y estado del objeto
     */
    @Override
    public String toString() {
        String estado = isCompletado() ? "Completada" : "Sin completar";
        return "ID:" + getId_tarea() + " Tarea URGENTE: " + getNombre() + " | " + estado;
    }

}
