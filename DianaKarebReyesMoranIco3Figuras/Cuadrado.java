
public class Cuadrado extends Figuras {

    private float lado;

    public Cuadrado(float lado) {
        super(0,0);
        this.lado = lado;
        Calcular();
    }
    private void Calcular(){
setArea(lado*lado);
setPerimetro(lado*4);
    
    }

    public float getLado() {
        return lado;
    }

    public void setLado(float lado) {
        this.lado = lado;
    }
}
