package part2.Triangulo;

import javax.swing.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Triangulo triangulo = new Triangulo();
        ArrayList<Triangulo> triangulos = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                String tipo = "";
                switch (j) {
                    case 0:
                        tipo = "lado A";
                        break;
                    case 1:
                        tipo = "lado B";
                        break;
                    case 2:
                        tipo = "lado C";
                        break;
                    default:
                        break;
                }
                JOptionPane.showMessageDialog(null, "Ingrese el valor del "+ tipo +" del triangulo Nº "+(i+1));
                float lado = Triangulo.solicitarDato();
                switch (j) {
                    case 0:
                        triangulo.setLadoA(lado);
                        break;
                    case 1:
                        triangulo.setLadoB(lado);
                        break;
                    case 2:
                        triangulo.setLadoC(lado);
                        break;
                    default:
                        break;
            }
            }
            JOptionPane.showMessageDialog(null, "Ingrese el valor de la base del tringualo Nº "+(i+1));
            float base = Triangulo.solicitarDato();
            triangulo.setBase(base);
            JOptionPane.showMessageDialog(null, "Ingrese el valor de la altura del tringualo Nº "+(i+1));
            float altura = Triangulo.solicitarDato();
            triangulo.setAltura(altura);
            triangulos.add(triangulo);
        }

        for (int i = 0; i < triangulos.size(); i++) {
            Triangulo t = triangulos.get(i);
            float area = t.calcularArea();
            float perimetro = t.calcularPerimetro();
            JOptionPane.showMessageDialog(null, "El area del triangulo Nº "+(i+1)+" es: "+area);
            JOptionPane.showMessageDialog(null, "El perimetro del triangulo Nº "+(i+1)+" es: "+perimetro);
        }

        float areaMayor = triangulos.get(0).calcularArea();
        if(areaMayor < triangulos.get(1).calcularArea()){
            areaMayor = triangulos.get(1).calcularArea();
        }
        if(areaMayor < triangulos.get(2).calcularArea()) {
            areaMayor = triangulos.get(2).calcularArea();
        }
        JOptionPane.showMessageDialog(null, "El area mayor es: "+areaMayor+" del triangulo Nº "+(triangulos.indexOf(areaMayor)+1));
    }
}
