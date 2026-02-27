package com.smarttask.smarttask;

public class TareaNormal extends Tarea {

    /**
     * Representa una tarea de tipo normal.
     */
    public TareaNormal(String nombre, String rol) {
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
        return "ID:" + getId_tarea() + " Tarea: " + getNombre() + " | " + estado;
    }
}
