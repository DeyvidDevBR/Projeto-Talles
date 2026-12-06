package br.edu.poo.m0022.view;
import br.edu.poo.m0022.dao.*;
import br.edu.poo.m0022.config.ConexaoDB;
import br.edu.poo.m0022.model.*;
import br.edu.poo.m0022.service.ViaCepService;
import br.edu.poo.m0022.util.Validador;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class Menu {
    private static final Scanner sc=new Scanner(System.in);
    private static final CategoriaDAO categorias=new CategoriaDAO();
    private static final ProdutoDAO produtos=new ProdutoDAO();
    private static final ViaCepService viaCep=new ViaCepService();

    public static void iniciar(){
        System.out.println("\n========== DEYVID BIKE STORE ==========");
        System.out.println("Aluno: Deyvid Francisco Ferreira Da Silva | Matricula: 2026130022");
        try{ConexaoDB.inicializar();System.out.println("MySQL conectado! Banco e tabelas prontos.");}
        catch(SQLException e){System.out.println("Falha na conexao: "+e.getMessage()); System.out.println("Confira se o MySQL esta rodando e se usuario/senha do .env estao corretos."); return;}
        int op;
        do {
            System.out.println("\n1 - Categorias\n2 - Produtos\n3 - Consultar CEP (ViaCEP)\n0 - Sair");
            op=inteiro("Opcao: ");
            try {switch(op){case 1->menuCategorias();case 2->menuProdutos();case 3->consultarCep();case 0->System.out.println("Ate logo!");default->System.out.println("Opcao invalida.");}}
            catch(SQLException e){System.out.println("Erro no banco: "+e.getMessage());}
            catch(IllegalArgumentException e){System.out.println("Validacao: "+e.getMessage());}
        } while(op!=0);
    }
    private static void menuCategorias() throws SQLException {
        int op; do {
            System.out.println("\n--- CATEGORIAS ---\n1 Cadastrar | 2 Listar | 3 Buscar | 4 Atualizar | 5 Excluir | 0 Voltar");
            op=inteiro("Opcao: ");
            switch(op){
                case 1->{String n=Validador.obrigatorio(le("Nome: "),"nome"); String d=le("Descricao (opcional): "); categorias.inserir(new Categoria(n,d.isBlank()?null:d.trim())); System.out.println("Categoria cadastrada.");}
                case 2->{List<Categoria> l=categorias.listarTodos(); if(l.isEmpty())System.out.println("Sem categorias."); else l.forEach(System.out::println);}
                case 3->{long id=Validador.id(le("ID: ")); System.out.println(categorias.buscarPorId(id).map(Object::toString).orElse("Nao encontrada."));}
                case 4->{long id=Validador.id(le("ID: ")); if(categorias.buscarPorId(id).isEmpty()){System.out.println("Nao encontrada.");break;} String n=Validador.obrigatorio(le("Novo nome: "),"nome"); String d=le("Nova descricao: "); System.out.println(categorias.atualizar(new Categoria(id,n,d.isBlank()?null:d))?"Atualizada.":"Nao atualizada.");}
                case 5->{long id=Validador.id(le("ID: ")); try{System.out.println(categorias.excluir(id)?"Excluida.":"Nao encontrada.");}catch(SQLException e){if("23000".equals(e.getSQLState()))System.out.println("Exclusao bloqueada: ha produtos vinculados.");else throw e;}}
                case 0->{} default->System.out.println("Opcao invalida.");
            }
        }while(op!=0);
    }
    private static void menuProdutos() throws SQLException {
        int op; do {
            System.out.println("\n--- PRODUTOS ---\n1 Cadastrar | 2 Listar | 3 Buscar | 4 Atualizar | 5 Excluir | 0 Voltar");
            op=inteiro("Opcao: ");
            switch(op){
                case 1->{if(categorias.listarTodos().isEmpty()){System.out.println("Cadastre uma categoria primeiro.");break;}
                    String n=Validador.obrigatorio(le("Nome: "),"nome"); String d=le("Descricao: ");
                    BigDecimal p=Validador.preco(le("Preco: ")); int q=Validador.quantidade(le("Estoque: "));
                    listarCategorias(); long cid=Validador.id(le("ID da categoria: "));
                    if(categorias.buscarPorId(cid).isEmpty())throw new IllegalArgumentException("Categoria nao existe.");
                    produtos.inserir(new Produto(n,d.isBlank()?null:d,p,q,cid)); System.out.println("Produto cadastrado.");}
                case 2->{List<Produto> l=produtos.listarTodos(); if(l.isEmpty())System.out.println("Sem produtos."); else l.forEach(System.out::println);}
                case 3->{long id=Validador.id(le("ID: ")); System.out.println(produtos.buscarPorId(id).map(Object::toString).orElse("Nao encontrado."));}
                case 4->{long id=Validador.id(le("ID: ")); if(produtos.buscarPorId(id).isEmpty()){System.out.println("Nao encontrado.");break;}
                    String n=Validador.obrigatorio(le("Novo nome: "),"nome"); String d=le("Nova descricao: ");
                    BigDecimal p=Validador.preco(le("Novo preco: ")); int q=Validador.quantidade(le("Novo estoque: "));
                    listarCategorias(); long cid=Validador.id(le("Novo ID da categoria: "));
                    if(categorias.buscarPorId(cid).isEmpty())throw new IllegalArgumentException("Categoria nao existe.");
                    System.out.println(produtos.atualizar(new Produto(id,n,d.isBlank()?null:d,p,q,cid,null))?"Atualizado.":"Nao atualizado.");}
                case 5->{long id=Validador.id(le("ID: ")); System.out.println(produtos.excluir(id)?"Excluido.":"Nao encontrado.");}
                case 0->{} default->System.out.println("Opcao invalida.");
            }
        }while(op!=0);
    }
    private static void listarCategorias() throws SQLException {categorias.listarTodos().forEach(System.out::println);}
    private static void consultarCep(){
        String cep=le("CEP: "); try{System.out.println("Endereco: "+viaCep.consultar(cep));}
        catch(IOException e){System.out.println("Erro ao acessar ViaCEP: "+e.getMessage());}
        catch(InterruptedException e){Thread.currentThread().interrupt();System.out.println("Consulta interrompida.");}
    }
    private static String le(String msg){System.out.print(msg);if(!sc.hasNextLine()){System.out.println("\nEntrada encerrada.");System.exit(0);}return sc.nextLine();}
    private static int inteiro(String msg){while(true){try{return Integer.parseInt(le(msg).trim());}catch(NumberFormatException e){System.out.println("Digite um numero inteiro.");}}}
}
