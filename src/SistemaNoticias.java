import java.util.ArrayList;
import java.util.List;

public class SistemaNoticias implements Sujeto {
    private final List<Observador> observadores = new ArrayList<>();
    private String ultimoReportero;
    private String ultimaNoticia;

    @Override
    public void registrarObservador(Observador observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    @Override
    public void eliminarObservador(Observador observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores() {
        for (Observador observador : observadores) {
            observador.actualizar(ultimoReportero, ultimaNoticia);
        }
    }

    public void publicarNoticia(String reportero, String noticia) {
        this.ultimoReportero = reportero;
        this.ultimaNoticia = noticia;
        notificarObservadores();
    }
}