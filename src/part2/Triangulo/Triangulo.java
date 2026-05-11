package part2.Triangulo;

import javax.swing.*;

public class Triangulo {
    private float base;
    private float altura;
    private float ladoA;
    private float ladoB;
    private float ladoC;

    public Triangulo() {
    }

    public Triangulo(float base, float altura, float ladoA, float ladoB, float ladoC) {
        this.base = base;
        this.altura = altura;
        this.ladoA = ladoA;
        this.ladoB = ladoB;
        this.ladoC = ladoC;
    }

    public float getBase() {
        return base;
    }

    public void setBase(float base) {
        this.base = base;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public float getLadoA() {
        return ladoA;
    }

    public void setLadoA(float ladoA) {
        this.ladoA = ladoA;
    }

    public float getLadoB() {
        return ladoB;
    }

    public void setLadoB(float ladoB) {
        this.ladoB = ladoB;
    }

    public float getLadoC() {
        return ladoC;
    }

    public void setLadoC(float ladoC) {
        this.ladoC = ladoC;
    }

    public float calcularArea() {
        return (base / altura)*2;
    }

    public float calcularPerimetro() {
        return ladoA + ladoB + ladoC;
    }

    static float solicitarDato() {
        float valor = Float.parseFloat(JOptionPane.showInputDialog(null, "Por ingrese el dato del triangulo"));
        if (valor < 0) {
            JOptionPane.showMessageDialog(null, "El valor no puede ser negativo. Por favor, ingrese un valor valido." + JOptionPane.ERROR_MESSAGE);
            return solicitarDato();
        } else {
            return valor;
        }
    }

    void mostrarArea() {
        JOptionPane.showMessageDialog(null, "El área del triángulo es: " + calcularArea());
    }

    void mostrarPerimetro() {
        JOptionPane.showMessageDialog(null, "El perímetro del triángulo es: " + calcularPerimetro());
    }
}
