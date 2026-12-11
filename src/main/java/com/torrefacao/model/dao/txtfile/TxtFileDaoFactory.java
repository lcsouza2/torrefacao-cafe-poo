/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.torrefacao.model.dao.txtfile;

import com.torrefacao.model.dao.DaoFactory;
import com.torrefacao.model.dao.ProdutorDao;


/**
 *
 * @author lcsouza2
 */
public class TxtFileDaoFactory extends DaoFactory {
    
    @Override
    public ProdutorDao getProdutorDao() {return new TxtFileProdutorDao();};
}
