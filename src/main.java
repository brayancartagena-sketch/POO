public class Main {
    public static void main(String[] args) {
        Coordenada inicio = new Coordenada(0, 0);
        Coordenada fin = new Coordenada(100, 100);
        
        Escenario mapa = new Escenario("Laboratorio", inicio, fin);
        Robot robot1 = new Robot(new Coordenada(2, 3), mapa);

        robot1.encender();
        robot1.avanzar(5);
        robot1.girar90("DERECHA");
        robot1.avanzar(10);
        robot1.apagar();
    }
}