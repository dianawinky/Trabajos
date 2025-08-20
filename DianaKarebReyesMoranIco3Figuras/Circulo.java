
public class Circulo extends Figuras {

    private float radio;
    private final float pi = 3.1416f;

    public Circulo(float radio) {
        super(0,0);
        this.radio = radio;
        calcular();
    }

    private void calcular() {
        setArea(pi * radio * radio);
        setPerimetro(2 * pi * radio);
    }

    public float getRadio() {
        return radio;
    }

    public void setRadio(float radio) {
        this.radio = radio;
        calcular();
    }
}
