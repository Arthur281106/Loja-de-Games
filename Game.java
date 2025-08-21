import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Game implements Serializable {
    private String nome;
    private String categoria;
    private double preco;
    private Desenvolvedor desenvolvedor;
    private List<Integer> avaliacoes = new ArrayList<>();
    private double desconto = 0.0;

    public Game(String nome, String categoria, double preco, Desenvolvedor dev) {
        this.nome = nome;
        this.categoria = categoria;
        this.preco = preco;
        this.desenvolvedor = dev;
    }

    public void adicionarAvaliacao(int estrelas) {
        if (estrelas >= 1 && estrelas <= 5) {
            avaliacoes.add(estrelas);
        }
    }

    public double getMediaAvaliacao() {
        if (avaliacoes.isEmpty()) return 0;
        return avaliacoes.stream().mapToInt(Integer::intValue).average().orElse(0);
    }

    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            desconto = percentual;
        }
    }

    public double getPrecoFinal() {
        return preco - (preco * desconto / 100);
    }

    public String getCategoria() {
        return categoria;
    }

    @Override
    public String toString() {
        return nome + " | Categoria: " + categoria +
               " | Preço: R$" + preco +
               " | Preço Final: R$" + getPrecoFinal() +
               " | Dev: " + desenvolvedor +
               " | Avaliação Média: " + String.format("%.1f", getMediaAvaliacao());
    }
}
