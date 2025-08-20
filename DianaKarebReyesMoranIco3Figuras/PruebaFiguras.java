public class PruebaFiguras{
public static void main(String[] args) {
    Circulo circulo= new Circulo(5);
    Cuadrado cuadrado=new Cuadrado(4);
    Triangulo triangulo=new Triangulo(2,5,2,5,8);

        System.out.println("---CIRCULO---");
        System.out.println("Radio: " + circulo.getRadio());
        System.out.println("Area: " + circulo.getArea());
        System.out.println("Perimetro: " + circulo.getPerimetro());

        System.out.println("---CUADRADO---");
        System.out.println("Lado: " + cuadrado.getLado());
        System.out.println("Area: " + cuadrado.getArea());
        System.out.println("Perimetro: " + cuadrado.getPerimetro());

        System.out.println("---TRIANGULO---");
        System.out.println("Base: " + triangulo.getBase());
        System.out.println("Altura: " + triangulo.getAltura());
        System.out.println("Area: " + triangulo.getArea());
        System.out.println("Perimetro: " + triangulo.getPerimetro());
    }
}


