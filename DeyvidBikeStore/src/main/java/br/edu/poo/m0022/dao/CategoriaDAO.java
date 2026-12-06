package br.edu.poo.m0022.dao;
import br.edu.poo.m0022.config.ConexaoDB;
import br.edu.poo.m0022.model.Categoria;
import java.sql.*;
import java.util.*;

public class CategoriaDAO {
    public void inserir(Categoria c) throws SQLException {
        String sql="INSERT INTO categorias(nome,descricao) VALUES(?,?)";
        try(Connection con=ConexaoDB.getConnection(); PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,c.getNome()); ps.setString(2,c.getDescricao()); ps.executeUpdate();
        }
    }
    public List<Categoria> listarTodos() throws SQLException {
        List<Categoria> lista=new ArrayList<>();
        try(Connection con=ConexaoDB.getConnection(); PreparedStatement ps=con.prepareStatement("SELECT * FROM categorias ORDER BY id"); ResultSet rs=ps.executeQuery()){
            while(rs.next()) lista.add(map(rs));
        } return lista;
    }
    public Optional<Categoria> buscarPorId(long id) throws SQLException {
        try(Connection con=ConexaoDB.getConnection(); PreparedStatement ps=con.prepareStatement("SELECT * FROM categorias WHERE id=?")){
            ps.setLong(1,id); try(ResultSet rs=ps.executeQuery()){return rs.next()?Optional.of(map(rs)):Optional.empty();}
        }
    }
    public boolean atualizar(Categoria c) throws SQLException {
        try(Connection con=ConexaoDB.getConnection(); PreparedStatement ps=con.prepareStatement("UPDATE categorias SET nome=?,descricao=? WHERE id=?")){
            ps.setString(1,c.getNome()); ps.setString(2,c.getDescricao()); ps.setLong(3,c.getId()); return ps.executeUpdate()>0;
        }
    }
    public boolean excluir(long id) throws SQLException {
        try(Connection con=ConexaoDB.getConnection(); PreparedStatement ps=con.prepareStatement("DELETE FROM categorias WHERE id=?")){
            ps.setLong(1,id); return ps.executeUpdate()>0;
        }
    }
    private Categoria map(ResultSet rs) throws SQLException {return new Categoria(rs.getLong("id"),rs.getString("nome"),rs.getString("descricao"));}
}
