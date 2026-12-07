package hu.nye.rushhour;

import hu.nye.rushhour.model.Vehicle;
import hu.nye.rushhour.model.Position;
import hu.nye.rushhour.persistence.BoardLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("Rush Hour");
        BoardLoader loader = new BoardLoader();
        try {
            System.out.println(loader.load(Path.of("map.txt")));
        } catch (IOException e) {
            System.out.println("Nem sikerült beolvasni: " + e.getMessage());
        }
    }
}