
public class PanelDePruebas {

    public static void main(String[] args) {

        // TODO: llamar a métodos de prueba
        probarTemperatura();
        probarContador();
        probarMensaje();
        probarCronometro();
    }

    public static void probarTemperatura() {
        Temperatura temperatura1 = new Temperatura(5, "F");
        Temperatura temperatura2 = new Temperatura(5, "C");
        System.out.println(temperatura1.mostrar());
        System.out.println(temperatura1.convertirACelsius());
        System.out.println(temperatura2.mostrar());
        System.out.println(temperatura2.convertirAFahrenheit());
    }

    public static void probarContador() {
        // TODO: probar incrementar, decrementar, reset
    }

    public static void probarMensaje() {
        // TODO: probar mayúsculas, minúsculas, contar palabras
    }

    public static void probarCronometro() {
        // TODO: iniciar, tic, pausar, mostrarTiempo
    }
}