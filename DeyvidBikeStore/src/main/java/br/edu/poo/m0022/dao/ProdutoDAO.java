package br.edu.poo.m0022.dao;
import br.edu.poo.m0022.config.ConexaoDB;
import br.edu.poo.m0022.model.Produto;
import java.sql.*;
import java.util.*;

public class ProdutoDAO {
    private static final String BASE="SELECT p.id,p.nome,p.descricao,p.preco,p.quantidade,p.categoria_id,c.nome AS categoria_nome FROM produtos p INNER JOIN categorias c ON c.id=p.categoria_id";
    public void inserir(Produto p) throws SQLException {
        String sql="INSERT INTO produtos(nome,descricao,preco,quantidade,categoria_id) VALUES(?,?,?,?,?)";
        try(Connection con=ConexaoDB.getConnection(); PreparedStatement ps=con.prepareStatement(sql)){
            preencher(ps,p); ps.executeUpdate();
        }
    }
    public List<Produto> listarTodos() throws SQLException {
        List<Produto> lista=new ArrayList<>();
        try(Connection con=ConexaoDB.getConnection(); PreparedStatement ps=con.prepareStatement(BASE+" ORDER BY p.id"); ResultSet rs=ps.executeQuery()){
            while(rs.next()) lista.add(map(rs));
        } return lista;
    }
    public Optional<Produto> buscarPorId(long id) throws SQLException {
        try(Connection con=ConexaoDB.getConnection(); PreparedStatement ps=con.prepareStatement(BASE+" WHERE p.id=?")){
            ps.setLong(1,id); try(ResultSet rs=ps.executeQuery()){return rs.next()?Optional.of(map(rs)):Optional.empty();}
        }
    }
    public boolean atualizar(Produto p) throws SQLException {
        String sql="UPDATE produtos SET nome=?,descricao=?,preco=?,quantidade=?,categoria_id=? WHERE id=?";
        try(Connection con=ConexaoDB.getConnection(); PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,p.getNome()); ps.setString(2,p.getDescricao()); ps.setBigDecimal(3,p.getPreco());
            ps.setInt(4,p.getQuantidade()); ps.setLong(5,p.getCategoriaId()); ps.setLong(6,p.getId());
            return ps.executeUpdate()>0;
        }
    }
    public boolean excluir(long id) throws SQLException {
        try(Connection con=ConexaoDB.getConnection(); PreparedStatement ps=con.prepareStatement("DELETE FROM produtos WHERE id=?")){
            ps.setLong(1,id); return ps.executeUpdate()>0;
        }
    }
    private void preencher(PreparedStatement ps,Produto p) throws SQLException {
        ps.setString(1,p.getNome()); ps.setString(2,p.getDescricao()); ps.setBigDecimal(3,p.getPreco());
        ps.setInt(4,p.getQuantidade()); ps.setLong(5,p.getCategoriaId());
    }
    private Produto map(ResultSet rs) throws SQLException {
        return new Produto(rs.getLong("id"),rs.getString("nome"),rs.getString("descricao"),rs.getBigDecimal("preco"),
            rs.getInt("quantidade"),rs.getLong("categoria_id"),rs.getString("categoria_nome"));
    }
}
