import br.com.alura.screenmatch.models.Episodio;
import br.com.alura.screenmatch.models.Filme;
import br.com.alura.screenmatch.models.Serie;
import br.com.alura.screenmatch.service.CalcularTempo;
import br.com.alura.screenmatch.service.FiltroRecomendacao;

public class Principal {
    public static void main(String[] args) {

        Filme meuFilme = new Filme();

        meuFilme.setNome("The Godfather");
        meuFilme.setAnoLancamento(1970);
        meuFilme.setDuracaoMinutos(180);

        meuFilme.exibirFicha();
        meuFilme.avalia(8);
        meuFilme.avalia(10);
        meuFilme.avalia(9);

        System.out.printf("Nota: %.2f%n", meuFilme.pegaMedia());
        System.out.println("Soma das avaliações: " + meuFilme.getSomaAvaliacoes());
        System.out.println("Total de avaliações: " + meuFilme.getTotalAvaliacoes());

        meuFilme.calcularTempo();

        System.out.println();
        System.out.println();

        Serie serie = new Serie();

        serie.setNome("Lost");
        serie.setAnoLancamento(2000);
        serie.setTemporadas(10);
        serie.setEpTemporadas(10);
        serie.setMinEp(50);

        serie.exibirFicha();

        System.out.println("Para maratonar Lost: " + serie.getDuracaoMinutos() + " minutos");

        CalcularTempo calcularTempo = new CalcularTempo();

        calcularTempo.inclui(meuFilme);
        calcularTempo.inclui(serie);

        calcularTempo.exibirTempoTotal();

        FiltroRecomendacao filtro = new FiltroRecomendacao();
        filtro.filtro(meuFilme);

        Episodio ep = new Episodio();
        ep.setNumero(1);
        ep.setSerie(serie);
        ep.setTotalVisualizacoes(300);
        filtro.filtro(ep);
    }
}
