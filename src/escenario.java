public class Escenario {
    private String nombre;
    private Coordenada esquinaInferior;
    private Coordenada esquinaSuperior;
    private Robot[] robots;

    public Escenario(String nombre, Coordenada esquinaInferior, Coordenada esquinaSuperior) {
        this.nombre = nombre;
        this.esquinaInferior = esquinaInferior;
        this.esquinaSuperior = esquinaSuperior;
        this.robots = new Robot[10];
    }

    public String darNombre() {
        return nombre;
    }

    public Coordenada darEsquinaInf() {
        return esquinaInferior;
    }

    public Coordenada darEsquinaSup() {
        return esquinaSuperior;
    }
}