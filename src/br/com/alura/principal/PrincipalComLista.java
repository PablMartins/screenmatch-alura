package br.com.alura.principal;

import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;
import br.com.alura.screenmatch.modelos.Titulo;

import java.util.ArrayList;

public class PrincipalComLista {
    public static void main(String[] args) {
        Filme meuFilme = new Filme("Kung Fu Panda 2", 2020);
        meuFilme.avalia(10);
        Filme outroFilme = new Filme("Kung Fu Panda 3", 2022);
        outroFilme.avalia(3);
        Filme filmeNovo = new Filme("Kung Fu Panda 1", 2018);
        filmeNovo.avalia(9);

        Serie lost = new Serie("Lost", 2001);

        ArrayList<Titulo> lista = new ArrayList<>();
        lista.add(filmeNovo);
        lista.add(meuFilme);
        lista.add(outroFilme);
        lista.add(lost);

        System.out.println(lista);
        for (Titulo item: lista) {
            System.out.println(item.getNome());
            if (item instanceof Filme filme && filme.getClassificacao() > 2) {
                System.out.println("Classificação : " + (filme.getClassificacao()));
            }
        }
    }
}
