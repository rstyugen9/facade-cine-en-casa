package com.ejemplo.cine.subsistemas;

/** Subsistema de luces: su única responsabilidad es la iluminación de la sala. */
public class SistemaLuces {

    private int nivel = 100; // porcentaje de intensidad

    public void atenuar(int porcentaje) {
        if (porcentaje < 0 || porcentaje > 100) {
            throw new IllegalArgumentException("El nivel de luces debe estar entre 0 y 100.");
        }
        nivel = porcentaje;
        System.out.println("   [Luces] Atenuadas al " + porcentaje + " %");
    }

    public void restaurar() {
        if (nivel != 100) {
            nivel = 100;
            System.out.println("   [Luces] Restauradas al 100 %");
        }
    }

    public int getNivel() { return nivel; }
}
