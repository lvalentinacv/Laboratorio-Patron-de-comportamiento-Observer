public class CanalTV implements Observador {
    @Override
    public void actualizar(String reportero, String noticia) {
        System.out.println("TV - " + noticia);
    }
}