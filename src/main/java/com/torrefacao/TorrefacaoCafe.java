package com.torrefacao;
import com.torrefacao.model.Produtor;
import com.torrefacao.util.UtilArquivoTxt;
import com.torrefacao.exception.PersistenciaException;
import java.util.List;
/**
 *
 * @author lcsouza2
 */
public class TorrefacaoCafe {
    public static void main(String[] args) {
        try {
            List<String> bloco = UtilArquivoTxt.lerBlocoLabel("./conf/settings.txt", "Default DAO Factory");
            System.out.println(bloco);
        } catch (PersistenciaException e) {
            System.out.println(e.getMessage());
        }
        
    }
}
