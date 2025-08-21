import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class LojaGames implements Serializable {
    private List<Game> games = new ArrayList<>();
    private static final String FILE_NAME = "games.dat";

    public void adicionarGame(Game game) {
        games.add(game);
    }

    public List<Game> getGames() {
        return games;
    }

    public void salvarEmArquivo() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(games);
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    public void carregarDeArquivo() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            games = (List<Game>) ois.readObject();
        } catch (Exception e) {
            games = new ArrayList<>();
        }
    }
}
