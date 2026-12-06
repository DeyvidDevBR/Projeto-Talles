package br.edu.poo.m0022.util;
import java.math.BigDecimal;
public final class Validador {
    private Validador(){}
    public static String obrigatorio(String v,String campo){
        if(v==null||v.isBlank()) throw new IllegalArgumentException("O campo "+campo+" e obrigatorio.");
        return v.trim();
    }
    public static BigDecimal preco(String v){
        try {BigDecimal n=new BigDecimal(v.trim().replace(",",".")); if(n.signum()<0) throw new IllegalArgumentException("Preco nao pode ser negativo."); return n;}
        catch(NumberFormatException e){throw new IllegalArgumentException("Preco invalido. Exemplo: 199.90");}
    }
    public static int quantidade(String v){
        try {int n=Integer.parseInt(v.trim()); if(n<0) throw new IllegalArgumentException("Quantidade nao pode ser negativa."); return n;}
        catch(NumberFormatException e){throw new IllegalArgumentException("Informe uma quantidade inteira valida.");}
    }
    public static long id(String v){
        try {long n=Long.parseLong(v.trim()); if(n<=0) throw new IllegalArgumentException("ID deve ser maior que zero."); return n;}
        catch(NumberFormatException e){throw new IllegalArgumentException("Informe um ID numerico valido.");}
    }
    public static String cep(String v){
        String limpo=v==null?"":v.replaceAll("\\D","");
        if(!limpo.matches("\\d{8}")) throw new IllegalArgumentException("CEP invalido. Digite 8 numeros.");
        return limpo;
    }
}
