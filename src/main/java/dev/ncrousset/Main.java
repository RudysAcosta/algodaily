package dev.ncrousset;


import dev.ncrousset.dao.AlgorithmDAO;
import dev.ncrousset.model.Algorithm;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {

        AlgorithmDAO dao = new AlgorithmDAO();
        List<Algorithm> all = dao.getAllAlgorithms();

        System.out.println("📋 Lista de algoritmos en la DB:");
        for (Algorithm algo : all) {
            System.out.println(algo);
        }


        Optional randomAlgo = dao.getRandomUnknown();
        if (randomAlgo.isPresent()) {
            System.out.println("🎲 Algoritmo aleatorio para practicar:");
            System.out.println(randomAlgo);
        } else {
            System.out.println("✅ Todos los algoritmos están marcados como known = true.");
        }

    }
}
