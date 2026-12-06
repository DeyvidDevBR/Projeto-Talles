package br.edu.poo.m0022.model;
public class Categoria {
    private long id;
    private String nome, descricao;
    public Categoria() {}
    public Categoria(String nome,String descricao) { this.nome=nome; this.descricao=descricao; }
    public Categoria(long id,String nome,String descricao) { this.id=id; this.nome=nome; this.descricao=descricao; }
    public long getId(){return id;} public void setId(long id){this.id=id;}
    public String getNome(){return nome;} public void setNome(String nome){this.nome=nome;}
    public String getDescricao(){return descricao;} public void setDescricao(String descricao){this.descricao=descricao;}
    @Override public String toString(){return "ID: "+id+" | Categoria: "+nome+" | Descricao: "+(descricao==null?"-":descricao);}
}
