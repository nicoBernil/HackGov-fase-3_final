package br.com.fiap.hackgov.model;

public class Solicitacao {

    private int id;
    private String protocolo;
    private String categoria;
    private String descricao;
    private String localizacao;
    private String status;
    private String historico;

    public Solicitacao() {}

    public int getId() {return id;}

    public void setId(int id) {this.id = id;}

    public String getProtocolo() {return protocolo;}

    public void setProtocolo(String protocolo) {this.protocolo = protocolo;}

    public String getCategoria() {return categoria;}

    public void setCategoria(String categoria) {this.categoria = categoria;}

    public String getDescricao() {return descricao;}

    public void setDescricao(String descricao) {this.descricao = descricao;}

    public String getLocalizacao() {return localizacao;}

    public void setLocalizacao(String localizacao) {this.localizacao = localizacao;}

    public String getStatus() {return status;}

    public void setStatus(String status) {this.status = status;}

    public String getHistorico() {return historico;}

    public void setHistorico(String historico) {this.historico = historico;}
}
