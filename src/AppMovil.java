public class AppMovil implements Observador {
    @Override
    public void actualizar(String reportero, String noticia) {
        System.out.println("App - " + noticia);
    }
}