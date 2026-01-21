public class Temperatura {

    private double valor;
    private String unidad; // "C" o "F"

    public Temperatura(double valor, String unidad) {
        this.valor = valor;
        this.unidad = unidad;
    }

    // 1 F = -17,2 C
    public double convertirACelsius() {
        double resultado = valor * -17.2;
        return resultado;
    }

    // 1 C = 33.8 F
    public double convertirAFahrenheit() {
        double resultado = valor * 33.8;
        return resultado;
    }

    public String mostrar() {
        return "Tenemos un valor de: " +  valor + " de la unidad: " + unidad;
    }
}