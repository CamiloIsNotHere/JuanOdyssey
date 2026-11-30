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

        for (int i = 0; i < partidas.size(); i++) {
            for (int j = i + 1; j < partidas.size(); j++) {
                int puntosI = Integer.parseInt(partidas.get(i).split(";")[1]);
                int puntosJ = Integer.parseInt(partidas.get(j).split(";")[1]);
                if (puntosJ > puntosI) {
                    String temporal = partidas.get(i);
                    partidas.set(i, partidas.get(j));
                    partidas.set(j, temporal);
                }
            }
        }
        return partidas.subList(0, Math.min(3, partidas.size()));
    }
}
