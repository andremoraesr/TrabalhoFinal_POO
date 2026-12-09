package trabalhoFinal.ui.alocacao;

import trabalhoFinal.alocacao.GerenciaAlocacao;
import trabalhoFinal.cliente.Cliente;
import trabalhoFinal.excecoes.GerenciamentoException;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JanelaCriarLocacao extends JFrame {
    JButton botaoSalvar = new JButton("Salvar locação");
    JButton botaoVoltar = new JButton("Voltar");
    JTextField ID = new JTextField(10);
    SpinnerNumberModel modelo = new SpinnerNumberModel(0, 0, 30, 1);

    JSpinner dias = new JSpinner(modelo);
    JPanel painel = new JPanel();

    public JanelaCriarLocacao(JFrame telaAnterior, String nome, GerenciaAlocacao controller) {
        setTitle("Criar locação");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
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
                int d = (Integer)dias.getValue();
                int id = Integer.parseInt(ID.getText());
                if(!ID.getText().isEmpty()) {
                    try {
                        controller.alocarEquip(nome, d, id);
                        ID.setText("");
                    } catch (GerenciamentoException exc)
                    {
                        JOptionPane.showMessageDialog(
                                JanelaCriarLocacao.this, exc.getMessage(), "Erro criação de alocação", JOptionPane.ERROR_MESSAGE
                        );
                    } catch (NumberFormatException exc)
                    {
                        JOptionPane.showMessageDialog(
                                JanelaCriarLocacao.this, exc.getMessage(), "Erro inserção dos dias", JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
                else {
                    JOptionPane.showMessageDialog(
                            JanelaCriarLocacao.this, "Campo Vazio", "Erro Campo", JOptionPane.ERROR_MESSAGE
                    );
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
