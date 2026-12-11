package com.torrefacao.model.dao;

import com.torrefacao.model.dao.txtfile.TxtFileDaoFactory;
import com.torrefacao.util.TipoPersistencia;
import com.torrefacao.exception.PersistenciaException;
import com.torrefacao.util.ConfigAplicacao;

/**
 *
 * @author lcsouza2
 */
public abstract class DaoFactory {
    
    public static DaoFactory getDefaultDaoFactory() {
        return getDaoFactory(ConfigAplicacao.getTipoPersistencia());
    }
    
    public static DaoFactory getDaoFactory(TipoPersistencia tipoPersistencia) {
        switch (tipoPersistencia) {
            case TipoPersistencia.TXT: 
                return new TxtFileDaoFactory();
            default:
                throw new PersistenciaException("Tipo de persistencia inválido");
        }
    }
    
    public abstract ProdutorDao getProdutorDao();
    
}
