package br.com.alura.screematch.CalculadoraDeTempo;

public class FiltroRecomendacao {

    public void filtro(Classificavel classificavel) {
        if (classificavel.getClassificacao() >= 4){
            System.out.println("FIlme Quente no momento!");
        } else if (classificavel.getClassificacao() >= 2) {
            System.out.println("FIlme bem avaliado no momento");
        } else{
            System.out.println("Adicione na lista de assistir ");
        }
    }
}
