public class Telefono implements Wifi, Bluetooth {

    @Override
    public void conectar() {
        // Llamo a la versión de Wifi
        Wifi.super.conectar();
        // Y luego mi mensaje propio
        System.out.println("Teléfono conectado. Resolviendo el conflicto entre Wifi y Bluetooth.");
    }

    // Si quitas esta sobrescritura, el compilador da este error:
    // ERROR: class Telefono inherits unrelated defaults for conectar()
    // from types Wifi and Bluetooth
    // Explicación: Las dos interfaces tienen un default conectar() igual,
    // y Java no sabe cuál elegir. Por eso obliga a sobrescribirlo en Telefono
    // para resolver el conflicto.
}
