package com.sgp.util;


public class ValidacoesCarro {

   
    private ValidacoesCarro() {
      
    }

  
     @param modelo O modelo do carro a ser validado
     @return true se o modelo for válido, false caso contrário
     
    public static boolean modeloValido(String modelo) {
        return !(modelo == null || modelo.trim().isEmpty());
    }

    
      
      @param modelo O modelo a ser verificado
      @return Mensagem de erro descritiva ou string vazia se válido
     
    public static String mensagemErroModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            return "Erro: O modelo não pode estar vazio!";
        }
        return "";
    }

    
      @param ano O ano de fabricação a ser validado
      @return true se o ano estiver no intervalo válido, false caso contrário
     
    public static boolean anoValido(int ano) {
        return ano >= 1900 && ano <= 2035;
    }

     @param ano O ano a ser verificado
     @return Mensagem de erro descritiva ou string vazia se válido
     
    public static String mensagemErroAno(int ano) {
        if (ano < 1900) {
            return "Erro: Ano muito antigo! O ano deve ser maior ou igual a 1900.";
        } else if (ano > 2035) {
            return "Erro: Ano inválido! O ano deve ser menor ou igual a 2035.";
        }
        return "";
    }

     @param preco O preço do carro a ser validado
     @return true se o preço estiver no intervalo válido, false caso contrário
     
    public static boolean precoValido(double preco) {
        return preco > 0.0 && preco <= 10_000_000.0;
    }

     @param preco O preço a ser verificado
     @return Mensagem de erro descritiva ou string vazia se válido
     
    public static String mensagemErroPreco(double preco) {
        if (preco <= 0.0) {
            return "Erro: O preço deve ser maior que zero!";
        } else if (preco > 10_000_000.0) {
            return "Erro: Preço muito alto! Valor máximo permitido é R$ 10.000.000,00.";
        }
        return "";
    }
}