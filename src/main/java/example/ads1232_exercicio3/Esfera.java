/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package example.ads1232_exercicio3;

/**
 *
 * @author camar
 */
public class Esfera {
    private double raio;

    public Esfera(double raio) {
        if (raio < 0) {
            System.out.println("Raio inválido!");
            this.raio = 0.0;
        } else {
            this.raio = raio;
        }
    }

    public double calcularArea() {
        return 4 * 3.1415 * (raio * raio);
    }

    public double calcularVolume() {
        return (4.0/3.0) * 3.1415 * (raio * raio * raio);
    }
}
