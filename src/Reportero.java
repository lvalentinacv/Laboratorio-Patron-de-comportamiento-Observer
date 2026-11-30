public class Reportero {
    private final String nombre;
    private final SistemaNoticias sistema;

    public Reportero(String nombre, SistemaNoticias sistema) {
        this.nombre = nombre;
        this.sistema = sistema;
    }

    public String getNombre() {
        return nombre;
    }

    public void enviarNoticia(String noticia) {
        sistema.publicarNoticia(nombre, noticia);
    }
}