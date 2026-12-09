public class Cancion implements Multimedia {
    private String titulo;

    public Cancion(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public void reproducir() {
        System.out.println("Reproduciendo la canción: " + titulo);
    }

    @Override
    public void grabar() {
        System.out.println("Grabando la canción: " + titulo);
    }
}