package Backend;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class Ranking {
    private static final Path ARCHIVO = Path.of("ranking.txt");

    public static void guardar(String nombre, int puntos, long segundos) {
        String linea = nombre.replace(";", "") + ";" + puntos + ";" + segundos + System.lineSeparator();
        try {
            Files.writeString(ARCHIVO, linea, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo guardar el ranking.", e);
        }
    }

    public static List<String> mejores() {
        List<String> partidas = new ArrayList<>();
        try {
            if (Files.exists(ARCHIVO)) {
                for (String linea : Files.readAllLines(ARCHIVO)) {
                    if (!linea.isBlank()) {
                        partidas.add(linea);
                    }
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer el ranking.", e);
        }

        mergeSort(partidas, 0, partidas.size() - 1);
        return partidas.subList(0, Math.min(3, partidas.size()));
    }

    private static void mergeSort(List<String> partidas, int izquierda, int derecha) {
        if (izquierda < derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            mergeSort(partidas, izquierda, medio);
            mergeSort(partidas, medio + 1, derecha);
            mezclar(partidas, izquierda, medio, derecha);
        }
    }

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

    private static int obtenerPuntos(String partida) {
        return Integer.parseInt(partida.split(";")[1]);
    }
}
