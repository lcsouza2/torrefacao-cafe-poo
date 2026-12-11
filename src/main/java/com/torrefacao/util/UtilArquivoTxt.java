package com.torrefacao.util;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;
import java.util.List;
import java.util.ArrayList;
import com.torrefacao.exception.PersistenciaException;
import java.io.BufferedReader;

/**
 *
 * @author lcsouza2
 */
public class UtilArquivoTxt {

    public static List<String> lerTodasLinhas(String path) {
        try {
            return Files.readAllLines(Path.of(path));
        } catch (IOException e) {
            throw new PersistenciaException("Erro lendo arquivo: " + path, e);
        }
    }

    public static List<String> lerBlocoLabel(String path, String label) {
        List<String> blocoAtual = new ArrayList<>();
        boolean buscando = false;

        try (BufferedReader reader = Files.newBufferedReader(Path.of(path))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String limpa = linha.trim();
                if (buscando) {
                    if (limpa.startsWith("[") && limpa.endsWith("]")) {
                        break;
                    }
                    if (linha.isEmpty()) continue;
                    blocoAtual.add(linha);
                } else if (limpa.equals("[" + label + "]")) {
                    buscando = true;
                }
            }
        } catch (IOException e) {
            throw new PersistenciaException("Erro lendo arquivo: " + path, e);
        }
        return blocoAtual;
    }

    public static void escreverTodasLinhas(String path, List<String> conteudo) {
        try {
            Files.write(Path.of(path), conteudo);
        } catch (IOException e) {
            throw new PersistenciaException("Erro gravando arquivo: " + path, e);
        }
    }
}
