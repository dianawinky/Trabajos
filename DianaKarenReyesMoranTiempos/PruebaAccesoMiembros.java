// Los miembros de la clase Tiempo1 no son accesibles.
public class PruebaAccesoMiembros {
    public static void main(String[] args) {
        Tiempo1 tiempo = new Tiempo1();
        tiempo.hora = 7;
        tiempo.minuto = 15;
        tiempo.segundo = 30;
    }
}
