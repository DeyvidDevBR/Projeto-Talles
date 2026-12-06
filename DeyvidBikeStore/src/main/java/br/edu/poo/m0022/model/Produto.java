package br.edu.poo.m0022.model;
import java.math.BigDecimal;
public class Produto {
    private long id, categoriaId;
    private String nome, descricao, categoriaNome;
    private BigDecimal preco;
    private int quantidade;
    public Produto() {}
    public Produto(String nome,String descricao,BigDecimal preco,int quantidade,long categoriaId) {
        this.nome=nome; this.descricao=descricao; this.preco=preco; this.quantidade=quantidade; this.categoriaId=categoriaId;
    }
    public Produto(long id,String nome,String descricao,BigDecimal preco,int quantidade,long categoriaId,String categoriaNome) {
        this(nome,descricao,preco,quantidade,categoriaId); this.id=id; this.categoriaNome=categoriaNome;
    }
    public long getId(){return id;} public void setId(long v){id=v;}
    public long getCategoriaId(){return categoriaId;} public void setCategoriaId(long v){categoriaId=v;}
    public String getNome(){return nome;} public void setNome(String v){nome=v;}
    public String getDescricao(){return descricao;} public void setDescricao(String v){descricao=v;}
    public BigDecimal getPreco(){return preco;} public void setPreco(BigDecimal v){preco=v;}
    public int getQuantidade(){return quantidade;} public void setQuantidade(int v){quantidade=v;}
    public String getCategoriaNome(){return categoriaNome;} public void setCategoriaNome(String v){categoriaNome=v;}
    @Override public String toString(){return "ID: "+id+" | Produto: "+nome+" | Preco: R$ "+preco+" | Estoque: "+quantidade+" | Categoria: "+(categoriaNome==null?categoriaId:categoriaNome);}
}
