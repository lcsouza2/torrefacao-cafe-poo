package com.torrefacao.util;

import com.torrefacao.exception.ConfiguracaoInvalidaException;
import java.util.List;

/**
 *
 * @author lcsouza2
 */
public class ConfigAplicacao {

    private static final String CAMINHO_ARQUIVO_CONFIG = "./conf/settings.txt";
    private static final String CAMINHO_DADOS_PRODUTOR = "./txt_data/produtor.txt";
    
    
    private static TipoPersistencia tipoPersistencia;

    public static TipoPersistencia getTipoPersistencia() {
        if (tipoPersistencia == null) {
            List<String> bloco = UtilArquivoTxt.lerBlocoLabel(
                    CAMINHO_ARQUIVO_CONFIG,
                    "Default DAO Factory"
            );

            if (bloco.isEmpty()) {
                throw new ConfiguracaoInvalidaException(
                        "Bloco de configuração do DAO vazio"
                );
            }

            String valor = bloco.get(0).trim().toUpperCase();
            try {
                tipoPersistencia = TipoPersistencia.valueOf(valor);
            } catch (IllegalArgumentException e) {
                throw new ConfiguracaoInvalidaException(
                        "Tipo de persistência inválido em " +
                        CAMINHO_ARQUIVO_CONFIG + ": " + valor,
                        e
                );
            }
        }
        return tipoPersistencia;
    }
    
    public static String getCaminhoDadosProdutor() {
        return CAMINHO_DADOS_PRODUTOR;
    }

}
