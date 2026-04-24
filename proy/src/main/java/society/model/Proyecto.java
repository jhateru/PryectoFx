package society.model;

public class Proyecto {
    private String nombreProyecto;
    private String complejidad; // "Baja", "Media", "Alta"
    private int horasTrabajadas;
    private Empleado empleadoResponsable;

    public Proyecto(String nombreProyecto, String complejidad, int horasTrabajadas, Empleado empleadoResponsable) {
        this.nombreProyecto = nombreProyecto;
        this.complejidad = complejidad;
        this.horasTrabajadas = horasTrabajadas;
        this.empleadoResponsable = empleadoResponsable;
    }

    public double calcularPagoBase() {
        return horasTrabajadas * empleadoResponsable.getTarifaHora();
    }

    public double calcularBonoComplejidad() {
        if ("Alta".equalsIgnoreCase(complejidad)) {
            return calcularPagoBase() * 0.20;
        }
        return 0.0;
    }

    public double calcularBonoSobretiempo() {
        if (horasTrabajadas > 160) {
            return calcularPagoBase() * 0.10;
        }
        return 0.0;
    }

    public double calcularPagoNeto() {
        double totalIngresos = calcularPagoBase() + calcularBonoComplejidad() + calcularBonoSobretiempo();
        return totalIngresos * 0.95; // Descuento del 5% de seguro
    }

    public String getDetalleCalculos() {
        double base = calcularPagoBase();
        double bonoC = calcularBonoComplejidad();
        double bonoS = calcularBonoSobretiempo();
        double neto = calcularPagoNeto();

        return String.format(
            "Proyecto: %s\n" +
            "Empleado: %s\n" +
            "Pago Base: S/ %.2f\n" +
            "Bono Complejidad (Alta): S/ %.2f\n" +
            "Bono Sobretiempo (>160h): S/ %.2f\n" +
            "Total Ingresos: S/ %.2f\n" +
            "Descuento Seguro (5%%): S/ %.2f\n" +
            "---------------------------\n" +
            "PAGO NETO FINAL: S/ %.2f",
            nombreProyecto, empleadoResponsable.getNombre(), base, bonoC, bonoS, 
            (base + bonoC + bonoS), (base + bonoC + bonoS) * 0.05, neto
        );
    }

    // Getters and Setters
    public String getNombreProyecto() { return nombreProyecto; }
    public void setNombreProyecto(String nombreProyecto) { this.nombreProyecto = nombreProyecto; }
    public String getComplejidad() { return complejidad; }
    public void setComplejidad(String complejidad) { this.complejidad = complejidad; }
    public int getHorasTrabajadas() { return horasTrabajadas; }
    public void setHorasTrabajadas(int horasTrabajadas) { this.horasTrabajadas = horasTrabajadas; }
    public Empleado getEmpleadoResponsable() { return empleadoResponsable; }
    public void setEmpleadoResponsable(Empleado empleadoResponsable) { this.empleadoResponsable = empleadoResponsable; }
}
