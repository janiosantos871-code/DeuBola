
import view.MenuPrincipal;
import service.GerenciadorPelada;
import service.ArquivoDados;

import javax.swing.*;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        GerenciadorPelada gerenciador = new GerenciadorPelada();
        ArquivoDados arquivo = new ArquivoDados();

        // CARREGAR DADOS ANTERIORES
        try {
            arquivo.carregar(gerenciador);
        } catch (IOException e) {
            System.out.println("Nenhum arquivo anterior encontrado.");
        }

        // ABRIR SISTEMA
        SwingUtilities.invokeLater(() -> {

            MenuPrincipal tela = new MenuPrincipal(gerenciador);

            tela.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

            tela.addWindowListener(new java.awt.event.WindowAdapter() {

                @Override
                public void windowClosing(java.awt.event.WindowEvent e) {

                    try {
                        arquivo.salvar(gerenciador);

                        JOptionPane.showMessageDialog(tela,
                                "Dados salvos com sucesso!");

                        tela.dispose();

                    } catch (IOException erro) {

                        JOptionPane.showMessageDialog(tela,
                                "Erro ao salvar os dados: "
                                        + erro.getMessage());
                    }
                }
            });

            tela.setVisible(true);
        });
    }
}
