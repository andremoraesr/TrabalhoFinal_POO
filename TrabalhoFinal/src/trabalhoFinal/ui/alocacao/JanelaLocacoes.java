package trabalhoFinal.ui.alocacao;

import trabalhoFinal.alocacao.GerenciaAlocacao;
import trabalhoFinal.cliente.Cliente;
import trabalhoFinal.excecoes.GerenciamentoException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaLocacoes extends JFrame {
    JButton botaoLocar = new JButton("Iniciar locação");
    JButton botaoDevolver = new JButton("Devolver");
    JButton botaoLista = new JButton("Listar locações ativas");
    JButton botaoHistorico = new JButton("Histórico de locações do cliente");
    JButton botaoDetalhes = new JButton("Detalhes de uma locação");
    JButton botaoVoltar = new JButton("Voltar");
    JTextField nomeCLI = new JTextField(20);
    JTextField idEq = new JTextField(20);

    JPanel painel = new JPanel(new GridLayout(5, 2, 10, 10));
    public JanelaLocacoes(JFrame telaAnterior, GerenciaAlocacao controller) {
        setTitle("Locações");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 500);
        getContentPane().add(painel);
        painel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        painel.add(new JLabel("Nome do cliente: "));
        painel.add(nomeCLI);
        painel.add(new JLabel("ID do equipamento: (somente se devolução)"));
        painel.add(idEq);
        painel.add(botaoLocar);
        painel.add(botaoDevolver);
        painel.add(botaoLista);
        painel.add(botaoHistorico);
        painel.add(botaoDetalhes);
        painel.add(botaoVoltar);

        botaoLocar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String n = nomeCLI.getText();
                if(!n.isEmpty()) {
                    nomeCLI.setText("");
                    new JanelaCriarLocacao(JanelaLocacoes.this, n, controller);
                    setVisible(false);
                }
                else System.out.println("\nCampo vazio.\n");
            }
        });

        botaoDevolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int id = -1;

                if(!idEq.getText().equals(""))
                    id = Integer.parseInt(idEq.getText());

                try {
                    if (idEq.getText().equals(""))
                        controller.devolucao(nomeCLI.getText(), id);
                    else
                        controller.devolucao(nomeCLI.getText(), id);
                } catch (GerenciamentoException exc)
                {
                    JOptionPane.showMessageDialog(
                            JanelaLocacoes.this, exc.getMessage(), "Erro devolução", JOptionPane.ERROR_MESSAGE
                    );
                }


                idEq.setText("");
                nomeCLI.setText("");
            }
        });

        botaoLista.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                controller.locacoesAtivas();
            }
        });

        botaoHistorico.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    controller.historicoCliente(nomeCLI.getText());
                    nomeCLI.setText("");
                } catch (GerenciamentoException exc)
                {
                    JOptionPane.showMessageDialog(
                            JanelaLocacoes.this, exc.getMessage(), "Erro Histórico Cliente", JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        botaoDetalhes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String n = nomeCLI.getText();
                if(!n.isEmpty()) {
                    new JanelaDetalhes(JanelaLocacoes.this, controller, n);
                    JanelaLocacoes.this.setVisible(false);
                }
            }
        });

        botaoVoltar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                telaAnterior.setVisible(true);
                dispose();
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
