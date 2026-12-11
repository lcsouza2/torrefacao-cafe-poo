package com.torrefacao.model.dao.txtfile;

import com.torrefacao.exception.PersistenciaException;
import com.torrefacao.model.Entidade;
import com.torrefacao.model.Produtor;
import com.torrefacao.model.dao.ProdutorDao;
import com.torrefacao.util.UtilArquivoTxt;
import com.torrefacao.util.ConfigAplicacao;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author lcsouza2
 */
public class TxtFileProdutorDao implements ProdutorDao {

    private Produtor montarProdutor(List<String> registros, int idxIdProdutor) {
        int idx = idxIdProdutor;
        return new Produtor(
                Integer.parseInt(registros.get(idx).trim()),
                registros.get(idx + 1),
                registros.get(idx + 2),
                registros.get(idx + 3),
                Integer.parseInt(registros.get(idx + 4).trim()),
                Boolean.parseBoolean(registros.get(idx + 5).trim())
        );
    }

    private List<String> getConteudoRegistros() {
        return UtilArquivoTxt.lerBlocoLabel(
                ConfigAplicacao.getCaminhoDadosProdutor(), "Registros"
        );
    }

    private void salvarRegistros(List<String> registros) {
        List<String> arquivoCompleto = new ArrayList<>();
        arquivoCompleto.add("[Número de registros]");
        arquivoCompleto.add(String.valueOf(registros.size() / 6));
        arquivoCompleto.add("[Registros]");
        arquivoCompleto.addAll(registros);
        UtilArquivoTxt.escreverTodasLinhas(
                ConfigAplicacao.getCaminhoDadosProdutor(),
                arquivoCompleto
        );
    }

    @Override
    public ArrayList<Produtor> getLista() {
        ArrayList<Produtor> produtorArray = new ArrayList<>();

        List<String> conteudoRegistros = getConteudoRegistros();

        for (int i = 0; i + 5 < conteudoRegistros.size(); i += 6) {
            produtorArray.add(montarProdutor(conteudoRegistros, i));
        }
        return produtorArray;
    }

    @Override
    public Produtor buscar(Entidade produtor) {
        if (produtor == null) {
            return null;
        }

        List<String> conteudoRegistros = getConteudoRegistros();

        int nextIdx = 0;
        while (nextIdx + 5 < conteudoRegistros.size()) {
            if (Integer.parseInt(conteudoRegistros.get(nextIdx).trim()) == produtor.getId()) {
                return montarProdutor(conteudoRegistros, nextIdx);
            } else {
                nextIdx += 6;
            }

        }
        return null;
    }

    @Override
    public boolean inserir(Produtor produtor) {
        if (produtor == null) {
            return false;
        }

        List<String> conteudoRegistros = getConteudoRegistros();

        int maior = 0;
        for (int i = 0; i + 5 < conteudoRegistros.size(); i += 6) {
            int atual = Integer.parseInt(conteudoRegistros.get(i).trim());
            if (atual > maior) {
                maior = atual;
            }
        }
        produtor.setId(maior + 1);

        conteudoRegistros.addAll(produtor.toStringList());

        try {
            salvarRegistros(conteudoRegistros);
            return true;

        } catch (PersistenciaException e) {
            return false;
        }
    }

    @Override
    public boolean alterar(Produtor produtor) {
        if (produtor == null) {
            return false;
        }

        List<String> conteudoRegistros = getConteudoRegistros();

        for (int i = 0; i + 5 < conteudoRegistros.size(); i += 6) {
            int atual = Integer.parseInt(conteudoRegistros.get(i).trim());
            if (atual == produtor.getId()) {
                List<String> produtorArray = produtor.toStringList();
                for (int j = 0; j < 6; j++) {
                    conteudoRegistros.set(i + j, produtorArray.get(j));
                }
                try {
                    salvarRegistros(conteudoRegistros);
                    return true;
                } catch (PersistenciaException e) {
                    return false;
                }
            }
        }
        return false;
    }

    @Override
    public boolean excluir(Entidade produtor) {
        if (produtor == null) {
            return false;
        }

        List<String> conteudoRegistros = getConteudoRegistros();

        for (int i = 0; i + 5 < conteudoRegistros.size(); i += 6) {
            int atual = Integer.parseInt(conteudoRegistros.get(i).trim());
            if (atual == produtor.getId()) {
                conteudoRegistros.subList(i, i + 6).clear();
                try {
                    salvarRegistros(conteudoRegistros);
                    return true;
                } catch (PersistenciaException e) {
                    return false;
                }
            }
        }
        return false;
    }
}
