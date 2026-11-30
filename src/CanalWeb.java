public class CanalWeb implements Observador {
    @Override
    public void actualizar(String reportero, String noticia) {
        System.out.println("Web - " + noticia);
    }
}