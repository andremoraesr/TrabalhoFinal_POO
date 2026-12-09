package Alocacao;

import CadastraCliente.Cliente;
import Excecoes.GerenciamentoException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaCriarLocacao extends JFrame {
    JButton botaoSalvar = new JButton("Salvar locação");
    JButton botaoVoltar = new JButton("Voltar");
    JTextField ID = new JTextField(10);
    JSpinner dias = new JSpinner();
    JPanel painel = new JPanel();

    public JanelaCriarLocacao(JFrame telaAnterior, String nome, GerenciaAlocacao controller) {
        setTitle("Criar locação");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 650);
        setLayout(new GridLayout(0, 2, 5, 10));
        getContentPane().add(painel);

        painel.add(new JLabel("Código ID do equipamento: "));
        painel.add(ID);
        painel.add(new JLabel("Dias de locação: "));
        painel.add(dias);
        painel.add(botaoSalvar);
        painel.add(botaoVoltar);

        setVisible(true);

        botaoSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(!ID.getText().isEmpty()) {
                    try {
                        int d = (Integer)dias.getValue();
                        int id = Integer.parseInt(ID.getText());
                        controller.alocarEquip(nome, d, id);
                        ID.setText("");
                    }
                    catch(GerenciamentoException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Erro ao alocar equipamento\n", JOptionPane.ERROR_MESSAGE);
                    }
                    catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, ex.getMessage(), "Informe um ID numérico válido", JOptionPane.ERROR_MESSAGE);
                    }
                }
                else {
                    System.out.println("\nCampo vazio.\n");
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
    }
}
