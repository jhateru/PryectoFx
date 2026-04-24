package society.model;

import java.io.Serializable;

public class Empleado implements Serializable {
    private String nombre;
    private String nivel;
    private double tarifaHora;

    public Empleado(String nombre, String nivel) {
        this.nombre = nombre;
        this.setNivel(nivel);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
        this.tarifaHora = calcularTarifa(nivel);
    }

    public double getTarifaHora() {
        return tarifaHora;
    }

    private double calcularTarifa(String nivel) {
        switch (nivel) {
            case "Junior": return 30.0;
            case "SemiSenior": return 45.0;
            case "Senior": return 60.0;
            default: return 0.0;
        }
    }

    @Override
    public String toString() {
        return nombre + " (" + nivel + ")";
    }
}
