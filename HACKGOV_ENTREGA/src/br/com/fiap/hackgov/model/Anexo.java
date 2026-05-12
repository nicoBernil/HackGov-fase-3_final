package br.com.fiap.hackgov.model;

public class Anexo {

    private int id;
    private String nomeArquivo;
    private String tipoArquivo;
    private String caminhoArquivo;

    public Anexo(){}

    public int getId() {return id;}

    public void setId(int id) {this.id = id;}

    public String getNomeArquivo() {return nomeArquivo;}

    public void setNomeArquivo(String nomeArquivo) {this.nomeArquivo = nomeArquivo;}

    public String getTipoArquivo() {return tipoArquivo;}

    public void setTipoArquivo(String tipoArquivo) {this.tipoArquivo = tipoArquivo;}

    public String getCaminhoArquivo() {return caminhoArquivo;}

    public void setCaminhoArquivo(String caminhoArquivo) {this.caminhoArquivo = caminhoArquivo;}
}
