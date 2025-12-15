package com.mycompany.mavenproject6;

import java.util.Scanner;

public class Clima {

    private final double[] temperaturas;

    public Clima() {
        temperaturas = new double[7];
    }

    public void ingresarTemperaturas() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese las temperaturas de la semana:");

        for (int i = 0; i < temperaturas.length; i++) {
            System.out.print("Día " + (i + 1) + ": ");
            temperaturas[i] = sc.nextDouble();
        }
    }

    public double calcularPromedioSemanal() {
        double suma = 0;
        for (double temp : temperaturas) {
            suma += temp;
        }
        return suma / temperaturas.length;
    }
}
