public class Sistema {
    private Escenario[] escenarios;
    private Tarea[] tareas;
    private Robot[] robots;

    public Sistema() {
        this.escenarios = new Escenario[5];
        this.tareas = new Tarea[10];
        this.robots = new Robot[10];
    }

    public void asignarTareaARobot(Tarea tarea, Robot robot) {
        System.out.println("Tarea '" + tarea.darDescripcion() + "' asignada al robot.");
    }

    public void quitarTareaARobot(Tarea tarea, Robot robot) {
        System.out.println("Tarea '" + tarea.darDescripcion() + "' removida del robot.");
    }
}