import br.com.alura.screematch.CalculadoraDeTempo.CalculadoraDeTempo;
import br.com.alura.screematch.CalculadoraDeTempo.FiltroRecomendacao;
import br.com.alura.screenmatch.modelos.Episodio;
import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        Filme meuFilme = new Filme();
        meuFilme.setNome("Kung Fu Panda 2");
        meuFilme.setAnoDeLancamento(2020);
        meuFilme.setDuracaoEmMinutos(150);

        Filme outroFilme = new Filme();
        outroFilme.setNome("Kung Fu Panda 3");
        outroFilme.setAnoDeLancamento(2020);
        outroFilme.setDuracaoEmMinutos(180);

        Filme filmeNovo = new Filme();
        filmeNovo.setNome("Kung Fu Panda 1");
        filmeNovo.setAnoDeLancamento(2017);
        filmeNovo.setDuracaoEmMinutos(160);

        ArrayList<Filme> listaDeFilmes = new ArrayList<>();
        listaDeFilmes.add(filmeNovo);
        listaDeFilmes.add(meuFilme);
        listaDeFilmes.add(outroFilme);
        System.out.println("Numero de filmes disponiveis: " + listaDeFilmes.size());
        System.out.println("Primeiro filme da franquia: " + listaDeFilmes.get(0).getNome());
        System.out.println(listaDeFilmes);
        System.out.println("toString do filme: " + listaDeFilmes.get(0).toString());

        meuFilme.exibeFichaTecnica();
        meuFilme.avalia(3);
        meuFilme.avalia(6);
        meuFilme.avalia(9);
        System.out.println(meuFilme.getTotalDeAvaliacoes());
        System.out.println(meuFilme.pegaMedia());

        Serie lost= new Serie();
        lost.setNome("Lost");
        lost.setAnoDeLancamento(2001);
        lost.exibeFichaTecnica();
        lost.setTemporadas(10);
        lost.setEpisodiosPorTemporada(10);
        lost.setMinutosPorEpisodio(50);
        System.out.println("Duração: " + lost.getDuracaoEmMinutos());

        CalculadoraDeTempo calculadora = new CalculadoraDeTempo();
        calculadora.inclui(meuFilme);
        calculadora.inclui(outroFilme);
        calculadora.inclui(lost);
        System.out.println(calculadora.getTempoTotal());

        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtro(meuFilme);

        Episodio episodio = new Episodio();
        episodio.setNumero(1);
        episodio.setTotalVisualizacoes(50000);
        filtro.filtro(episodio);

    }
}
