package Backend;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Guarda partidas y obtiene las tres puntuaciones más altas.
 */
public class Ranking {
    private static Path ARCHIVO = Path.of("ranking.txt");

    /**
     * Añade una partida al archivo de ranking.
     *
     * @param nombre nombre del jugador
     * @param puntos puntuación obtenida
     * @param segundos duración de la partida en segundos
     * @throws IllegalStateException si no se puede escribir el archivo
     */
    public static void guardar(String nombre, int puntos, long segundos) {
        String linea = nombre.replace(";", "") + ";" + puntos + ";" + segundos + System.lineSeparator();
        try {
            Files.writeString(ARCHIVO, linea, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo guardar el ranking.", e);
        }
    }

    /**
     * Lee las partidas y devuelve las tres mejor puntuadas.
     *
     * @return partidas ordenadas de mayor a menor puntuación
     * @throws IllegalStateException si no se puede leer el archivo
     */
    public static List<String> mejores() {
        List<String> partidas = new ArrayList<>();
        try {
            if (Files.exists(ARCHIVO)) {
                for (String linea : Files.readAllLines(ARCHIVO)) {
                    if (!linea.isBlank()) {
                        String[] datos = linea.split(";", -1);
                        try {
                            if (datos.length == 3 && !datos[0].isBlank()) {
                                Integer.parseInt(datos[1]);
                                Long.parseLong(datos[2]);
                                partidas.add(linea);
                            } else {
                                System.err.println("Se omitió una partida inválida del ranking.");
                            }
                        } catch (NumberFormatException e) {
                            System.err.println("Se omitió una partida inválida del ranking: " + linea);
                        }
                    }
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer el ranking.", e);
        }

        mergeSort(partidas, 0, partidas.size() - 1);
        return partidas.subList(0, Math.min(3, partidas.size()));
    }

    /**
     * Ordena las partidas por puntuación mediante Merge Sort.
     *
     * @param partidas partidas que se ordenarán
     * @param izquierda inicio del rango que se ordenará
     * @param derecha límite del rango que se ordenará
     */
    private static void mergeSort(List<String> partidas, int izquierda, int derecha) {
        if (izquierda < derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            mergeSort(partidas, izquierda, medio);
            mergeSort(partidas, medio + 1, derecha);
            mezclar(partidas, izquierda, medio, derecha);
        }
    }

    /**
     * Combina dos rangos ordenados de partidas.
     *
     * @param partidas lista que contiene los rangos
     * @param izquierda inicio del primer rango
     * @param medio límite del primer rango
     * @param derecha límite del segundo rango
     */
    private static void mezclar(List<String> partidas, int izquierda, int medio, int derecha) {
        String[] temporal = new String[derecha - izquierda + 1];
        int i = izquierda;
        int j = medio + 1;
        int k = 0;

        while (i <= medio && j <= derecha) {
            if (obtenerPuntos(partidas.get(i)) >= obtenerPuntos(partidas.get(j))) {
                temporal[k++] = partidas.get(i++);
            } else {
                temporal[k++] = partidas.get(j++);
            }
        }
        while (i <= medio) {
            temporal[k++] = partidas.get(i++);
        }
        while (j <= derecha) {
            temporal[k++] = partidas.get(j++);
        }
        for (int indice = 0; indice < temporal.length; indice++) {
            partidas.set(izquierda + indice, temporal[indice]);
        }
    }

    /**
     * Extrae la puntuación de una línea del archivo de ranking.
     *
     * @param partida línea con los datos separados por punto y coma
     * @return puntuación de la partida
     */
    private static int obtenerPuntos(String partida) {
        return Integer.parseInt(partida.split(";")[1]);
    }
}
