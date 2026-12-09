public class InterfacesExtendidas {
    public static void main(String[] args) {
        Cancion cancion = new Cancion("Mi canción");

        // Misma instancia, 3 variables de distinto tipo
        Reproducible r = cancion;
        Grabable g = cancion;
        Multimedia m = cancion;

        r.reproducir();
        // r.grabar(); // ERROR: Cannot resolve method 'grabar'
        // Con variable Reproducible solo puedes llamar a reproducir(),
        // porque el compilador solo ve el tipo declarado, Reproducible,
        // aunque el objeto sea una Cancion que sí sabe grabar.

        g.grabar();
        // g.reproducir(); // ERROR: Cannot resolve method 'reproducir'
        // Con variable Grabable solo puedes llamar a grabar(), por lo mismo.

        m.reproducir();
        m.grabar();
        // Con variable Multimedia puedes llamar a los dos,
        // porque Multimedia extiende a Reproducible y a Grabable,
        // así que hereda los dos métodos.

        System.out.println("--- Parte B ---");
        Telefono t = new Telefono();
        t.conectar();
    }
}

