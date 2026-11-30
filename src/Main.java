import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SistemaNoticias sistema = new SistemaNoticias();

        // 3 tipos de salida (suscriptores)
        Observador web = new CanalWeb();
        Observador tv = new CanalTV();
        Observador app = new AppMovil();

        sistema.registrarObservador(web);
        sistema.registrarObservador(tv);
        sistema.registrarObservador(app);

        // 4 reporteros
        Reportero r1 = new Reportero("Reportero 1", sistema);
        Reportero r2 = new Reportero("Reportero 2", sistema);
        Reportero r3 = new Reportero("Reportero 3", sistema);
        Reportero r4 = new Reportero("Reportero 4", sistema);

        // Simulación inicial similar al enunciado
        System.out.println("Esperando noticia: " + r1.getNombre() + " - La bolsa ha caído");
        r1.enviarNoticia("La bolsa ha caído");

        // Ejemplo de desuscripción temporal de TV y App para una noticia solo en Web
        sistema.eliminarObservador(tv);
        sistema.eliminarObservador(app);
        System.out.println("Esperando noticia: " + r3.getNombre() + " - El Real Madrid de nuevo gana la Champions");
        r3.enviarNoticia("El Real Madrid de nuevo gana la Champions");

        // Restauramos canales y probamos otros reporteros
        sistema.registrarObservador(tv);
        sistema.registrarObservador(app);

        System.out.println("Esperando noticia: " + r2.getNombre() + " - Nuevo récord de precipitaciones en la región");
        r2.enviarNoticia("Nuevo récord de precipitaciones en la región");

        System.out.println("Esperando noticia: " + r4.getNombre() + " - Se aprueba el nuevo presupuesto universitario");
        r4.enviarNoticia("Se aprueba el nuevo presupuesto universitario");

        // Entrada interactiva opcional por consola
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("\n¿Deseas introducir una noticia manual? (1-4 para reportero, 0 para salir): ");
            while (scanner.hasNextLine()) {
                String linea = scanner.nextLine().trim();
                if (linea.equals("0") || linea.isEmpty()) {
                    break;
                }
                Reportero elegido = switch (linea) {
                    case "1" -> r1;
                    case "2" -> r2;
                    case "3" -> r3;
                    case "4" -> r4;
                    default -> null;
                };
                if (elegido == null) {
                    System.out.println("Opción no válida. Usa 1, 2, 3, 4 o 0 para salir:");
                    continue;
                }
                System.out.println("Escribe la noticia:");
                String noticia = scanner.nextLine().trim();
                System.out.println("Esperando noticia: " + elegido.getNombre() + " - " + noticia);
                elegido.enviarNoticia(noticia);
                System.out.println("\nSiguiente reportero (1-4) o 0 para salir:");
            }
        }
    }
}