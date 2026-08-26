public class Tarea {
    private String descripcion;
    private int prioridad;

    public Tarea(String descripcion, int prioridad) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
    }

    public String darDescripcion() {
        return descripcion;
    }

    public int darPrioridad() {
        return prioridad;
    }

    public int cambiarPrioridad(int nuevaPrioridad) {
        this.prioridad = nuevaPrioridad;
        return this.prioridad;
    }

    public String cambiarDescripcion(String nuevaDescripcion) {
        this.descripcion = nuevaDescripcion;
        return this.descripcion;
    }
}