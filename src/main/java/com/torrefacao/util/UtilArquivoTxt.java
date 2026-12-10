package com.torrefacao.util;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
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
                    blocoAtual.add(linha);
                } else if (limpa.replace("[]", '').equals(label)) {
                    buscando = true;
                }
            }
        } catch(IOException e) {
            throw new PersistenciaException("Erro lendo arquivo: " + path, e);
        }
        return blocoAtual;
    }

    public static void adicionarAoFinal(String path, String conteudo) {
        try {
            Files.writeString(
                    Path.of(path),
                    conteudo,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            throw new PersistenciaException("Erro gravando no arquivo: " + path, e);
        }
    }
}
