package com.torrefacao.model.dao;

import com.torrefacao.model.Produtor;
import com.torrefacao.model.Entidade;
import java.util.ArrayList;

/**
 *
 * @author lcsouza2
 */

public interface ProdutorDao {
    ArrayList<Produtor> getLista();
    Produtor buscar(Entidade produtor);
    boolean inserir(Produtor produtor);
    boolean alterar(Produtor produtor);
    boolean excluir(Entidade produtor);
}
