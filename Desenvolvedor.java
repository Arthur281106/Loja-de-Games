import java.io.Serializable;

public class Desenvolvedor implements Serializable {
    private String nome;
    private String pais;

    public Desenvolvedor(String nome, String pais) {
        this.nome = nome;
        this.pais = pais;
    }

    @Override
    public String toString() {
        return nome + " (" + pais + ")";
    }
}
