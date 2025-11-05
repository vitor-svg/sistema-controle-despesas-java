// Classe responsável por representar e gerenciar usuários

import java.io.*;
import java.security.MessageDigest;
import java.util.*;

public class Usuario {
    private String login;
    private String senhaCriptografada;
    private static final String ARQUIVO_USUARIOS = "data/usuarios.txt";

    public Usuario(String login, String senha) {
        this.login = login;
        this.senhaCriptografada = criptografarSenha(senha);
    }

    private String criptografarSenha(String senha) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(senha.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            return senha;
        }
    }

    public void salvar() {
        try (FileWriter fw = new FileWriter(ARQUIVO_USUARIOS, true)) {
            fw.write(login + ";" + senhaCriptografada + "\n");
        } catch (IOException e) {
            System.out.println("Erro ao salvar usuário.");
        }
    }

    public static void listarUsuarios() {
        try (Scanner sc = new Scanner(new File(ARQUIVO_USUARIOS))) {
            System.out.println("\n=== Usuários Cadastrados ===");
            while (sc.hasNextLine()) {
                String[] dados = sc.nextLine().split(";");
                System.out.println("Login: " + dados[0]);
            }
        } catch (IOException e) {
            System.out.println("Nenhum usuário cadastrado.");
        }
    }
}
