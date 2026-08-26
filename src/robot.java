public class Robot {
    private boolean estaEncendido;
    private Coordenada coordenada;
    private Escenario escenario;
    private Tarea[] tareas;

    public Robot(Coordenada coordenadaInicial, Escenario escenario) {
        this.coordenada = coordenadaInicial;
        this.escenario = escenario;
        this.estaEncendido = false;
        this.tareas = new Tarea[5];
    }

    public boolean darEstado() {
        return estaEncendido;
    }

    public void encender() {
        this.estaEncendido = true;
        System.out.println("El robot se ha encendido.");
    }

    public void apagar() {
        this.estaEncendido = false;
        System.out.println("El robot se ha apagado.");
    }

    public void girar90(String sentido) {
        System.out.println("El robot giro 90 grados hacia la " + sentido);
    }

    public Coordenada darCoordenadas() {
        return coordenada;
    }

    public void avanzar(int distancia) {
        if (estaEncendido) {
            // Simulacion de avance cambiando las coordenadas
            int nuevoX = coordenada.darX() + distancia;
            int nuevoY = coordenada.darY() + distancia;
            this.coordenada = new Coordenada(nuevoX, nuevoY);
            
            System.out.println("El robot se esta moviendo a la posicion X: " + nuevoX + ", Y: " + nuevoY);
        } else {
            System.out.println("No se puede mover, el robot esta apagado.");
        }
    }

    public Tarea[] darTareas() {
        return tareas;
    }
}