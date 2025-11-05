// Classe que gerencia tipos de despesa e salva em arquivo

import java.io.*;
import java.util.*;

public class TipoDespesa {
    private static final String ARQUIVO_TIPOS = "data/tipos_despesa.txt";

    public static void adicionarTipo(String tipo) {
        try (FileWriter fw = new FileWriter(ARQUIVO_TIPOS, true)) {
            fw.write(tipo + "\n");
        } catch (IOException e) {
            System.out.println("Erro ao gravar tipo de despesa.");
        }
    }

    public static List<String> listarTipos() {
        List<String> tipos = new ArrayList<>();
        try (Scanner sc = new Scanner(new File(ARQUIVO_TIPOS))) {
            while (sc.hasNextLine()) tipos.add(sc.nextLine());
        } catch (IOException e) {
            System.out.println("Nenhum tipo cadastrado ainda.");
        }
        return tipos;
    }
}
