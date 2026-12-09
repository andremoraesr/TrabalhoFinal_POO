package trabalhoFinal.ui.alocacao;

import trabalhoFinal.alocacao.GerenciaAlocacao;
import trabalhoFinal.excecoes.GerenciamentoException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaDetalhes {
    JFrame janela = new JFrame("Detalhes da locação");
    JPanel painel = new JPanel();
    JButton botaoVoltar = new JButton("Voltar");
    JLabel infoLoc = new JLabel();

    public JanelaDetalhes(JFrame telaAnterior, GerenciaAlocacao controller, String nome) {
        janela.setSize(1000, 800);
        janela.setLayout(new BorderLayout());
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

        try {
            String s = controller.buscaCliente(nome).toString();
            infoLoc.setText(s);
        } catch (GerenciamentoException e) {
            infoLoc.setText("Cliente não encontrado.");
        }

        painel.add(infoLoc);

        janela.getContentPane().add(painel);

        botaoVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                telaAnterior.setVisible(true);
                janela.dispose();
            }
        });

        painel.add(botaoVoltar);
        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }
}