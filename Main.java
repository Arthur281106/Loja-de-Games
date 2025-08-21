import javax.swing.*;
import java.awt.*;

public class Main {
    private LojaGames loja = new LojaGames();
    private JTextArea output;

    public Main() {
        loja.carregarDeArquivo();

    if (loja.getGames().isEmpty()) {
        Desenvolvedor dev1 = new Desenvolvedor("CD Projekt", "Polônia");
        Desenvolvedor dev2 = new Desenvolvedor("Nintendo", "Japão");
        Desenvolvedor dev3 = new Desenvolvedor("Maxis Blind Squirrel Entertainment", "Eua");
        Desenvolvedor dev4 = new Desenvolvedor("Dontnod Entertainment", "Eua");

        Game g1 = new Game("The Witcher 3", "RPG", 120.0, dev1);
        g1.adicionarAvaliacao(5);
        g1.aplicarDesconto(10);

        Game g2 = new Game("Zelda: Breath of the Wild", "Aventura", 300.0, dev2);
        g2.adicionarAvaliacao(4);

        Game g3 = new Game("The Sims 4", "Simulação", 200.0, dev3);
        g3.adicionarAvaliacao(3);
        g3.aplicarDesconto(30);

        Game g4 = new Game("Life is Strange", "Aventura", 40.0, dev4);
        g4.adicionarAvaliacao(5);

        loja.adicionarGame(g1);
        loja.adicionarGame(g2);
        loja.adicionarGame(g3);
        loja.adicionarGame(g4);
    }


        JFrame frame = new JFrame("Loja de Games");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());

        output = new JTextArea();
        output.setEditable(false);
        panel.add(new JScrollPane(output), BorderLayout.CENTER);

        JButton listarBtn = new JButton("Listar Games");
        JButton adicionarBtn = new JButton("Adicionar Game");
        JButton salvarBtn = new JButton("Salvar Dados");

        JPanel buttons = new JPanel();
        buttons.add(listarBtn);
        buttons.add(adicionarBtn);
        buttons.add(salvarBtn);
        panel.add(buttons, BorderLayout.SOUTH);

        listarBtn.addActionListener(e -> {
            output.setText("");
            for (Game g : loja.getGames()) {
                output.append(g.toString() + "\n");
            }
        });

        adicionarBtn.addActionListener(e -> {
            String nome = JOptionPane.showInputDialog("Nome do jogo:");
            String categoria = JOptionPane.showInputDialog("Categoria:");
            double preco = Double.parseDouble(JOptionPane.showInputDialog("Preço:"));
            String devNome = JOptionPane.showInputDialog("Nome do desenvolvedor:");
            String devPais = JOptionPane.showInputDialog("País do desenvolvedor:");

            Desenvolvedor dev = new Desenvolvedor(devNome, devPais);
            Game novoGame = new Game(nome, categoria, preco, dev);

            int estrelas = Integer.parseInt(JOptionPane.showInputDialog("Avaliação (1 a 5):"));
            novoGame.adicionarAvaliacao(estrelas);

            double desconto = Double.parseDouble(JOptionPane.showInputDialog("Desconto (%):"));
            novoGame.aplicarDesconto(desconto);

            loja.adicionarGame(novoGame);
            JOptionPane.showMessageDialog(frame, "Game adicionado!");
        });

        salvarBtn.addActionListener(e -> {
            loja.salvarEmArquivo();
            JOptionPane.showMessageDialog(frame, "Dados salvos com sucesso!");
        });

        frame.add(panel);
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new Main();
    }
}
