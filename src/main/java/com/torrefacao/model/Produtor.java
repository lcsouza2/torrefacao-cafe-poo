package com.torrefacao.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author lcsouza2
 */

public class Produtor implements Entidade {
    private int id;
    private String nome;
    private String regiao;
    private String telefone;
    private int altitudeMetros;
    private boolean possuiCertificacao;
    
    public Produtor(
        int id, 
        String nome, 
        String regiao, 
        String telefone, 
        int altitudeMetros, 
        boolean possuiCertificacao
    ) {
        this.id = id;
        this.nome = nome;
        this.regiao = regiao;
        this.telefone = telefone;
        this.altitudeMetros = altitudeMetros;
        this.possuiCertificacao = possuiCertificacao;
    }
    
    public Produtor() {     
    }
    
    public Produtor(int id) {
        this.id = id;
    }
    
    public Produtor( 
        String nome, 
        String regiao, 
        String telefone, 
        int altitudeMetros, 
        boolean possuiCertificacao
    ) {
        this.nome = nome;
        this.regiao = regiao;
        this.telefone = telefone;
        this.altitudeMetros = altitudeMetros;
        this.possuiCertificacao = possuiCertificacao;
    }    
    
    @Override
    public int getId() {
        return id;
    }
    
    @Override
    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRegiao() {
        return regiao;
    }

    public void setRegiao(String regiao) {
        this.regiao = regiao;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public int getAltitudeMetros() {
        return altitudeMetros;
    }

    public void setAltitudeMetros(int altitudeMetros) {
        this.altitudeMetros = altitudeMetros;
    }

    public boolean getPossuiCertificacao() {
        return possuiCertificacao;
    }

    public void setPossuiCertificacao(boolean possuiCertificacao) {
        this.possuiCertificacao = possuiCertificacao;
    }
    
    public String getFaixaAltitude() {
        if (this.altitudeMetros >= 1200) {
            return "Alta Montanha";
        } else if (this.altitudeMetros >= 900) {
            return "Média Altitude";
        } else {
            return "Baixa Altitude";
        }
    }
    
    @Override
    public String toString() {
        return  """
                Produtor %s | ID: %d 
                \tRegião: %s
                \tTelefone: %s
                \tAltitude: %d | %s
                \tPossui certificação: %s"""
               .formatted(
                       this.getNome(), 
                       this.getId(),
                       this.getRegiao(),
                       this.getTelefone(),
                       this.getAltitudeMetros(),
                       this.getFaixaAltitude(),
                       this.getPossuiCertificacao() ? "Sim" : "Não"
               );
    }
    
    public List<String> toStringList() {
        ArrayList<String> produtor = new ArrayList<String>();
        produtor.add(Integer.toString(this.id));
        produtor.add(this.nome);
        produtor.add(this.regiao);
        produtor.add(this.telefone);
        produtor.add(Integer.toString(this.altitudeMetros));
        produtor.add(Boolean.toString(this.possuiCertificacao));
        return produtor;
    }
}
