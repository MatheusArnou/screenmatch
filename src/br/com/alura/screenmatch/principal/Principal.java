import br.com.alura.screenmatch.models.Episodio;
import br.com.alura.screenmatch.models.Filme;
import br.com.alura.screenmatch.models.Serie;
import br.com.alura.screenmatch.service.CalcularTempo;
import br.com.alura.screenmatch.service.FiltroRecomendacao;

import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {

        Filme meuFilme = new Filme("The Godfather",1970);

        //
        meuFilme.setAnoLancamento(1970);
        meuFilme.setDuracaoMinutos(180);

        meuFilme.exibirFicha();
        meuFilme.avalia(8);
        meuFilme.avalia(10);
        meuFilme.avalia(9);

        Filme outroFilme = new Filme("Avatar",2023);
//        outroFilme.setNome("Avatar");
        outroFilme.setAnoLancamento(2023);
        outroFilme.setDuracaoMinutos(210);
        outroFilme.exibirFicha();
        outroFilme.avalia(7);
        outroFilme.avalia(7);
        outroFilme.avalia(5);
        System.out.printf("Nota: %.2f%n", outroFilme.pegaMedia());
        System.out.println("Soma das avaliações: " + outroFilme.getSomaAvaliacoes());
        System.out.println("Total de avaliações: " + outroFilme.getTotalAvaliacoes());

        outroFilme.calcularTempo();

        System.out.println("");
        System.out.printf("Nota: %.2f%n", meuFilme.pegaMedia());
        System.out.println("Soma das avaliações: " + meuFilme.getSomaAvaliacoes());
        System.out.println("Total de avaliações: " + meuFilme.getTotalAvaliacoes());

        meuFilme.calcularTempo();

        System.out.println();
        System.out.println();

        Serie serie = new Serie("Lost",2000);

//        serie.setNome("Lost");
//        serie.setAnoLancamento(2000);
        serie.setTemporadas(10);
        serie.setEpTemporadas(10);
        serie.setMinEp(50);

        serie.exibirFicha();

        System.out.println("Para maratonar Lost: " + serie.getDuracaoMinutos() + " minutos");

        CalcularTempo calcularTempo = new CalcularTempo();

        calcularTempo.inclui(meuFilme);
        calcularTempo.inclui(serie);
        calcularTempo.inclui(outroFilme);

        calcularTempo.exibirTempoTotal();

        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtro(meuFilme);

        Episodio ep = new Episodio();
        ep.setNumero(1);
        ep.setSerie(serie);
        ep.setTotalVisualizacoes(300);
        filtro.filtro(ep);

        filtro.filtro(outroFilme);

        ArrayList<Filme> listaFimes = new ArrayList<>();
        listaFimes.add(meuFilme);
        listaFimes.add(outroFilme);
        System.out.println("Tamanho da lista " + listaFimes.size());
        System.out.println("Primeiro filme " + listaFimes.get(0).getNome());
        System.out.println("toString " + listaFimes.get(0).toString());
    }
}
