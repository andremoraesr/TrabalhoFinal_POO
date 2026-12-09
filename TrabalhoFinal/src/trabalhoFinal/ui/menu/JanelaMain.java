package trabalhoFinal.ui.menu;

import trabalhoFinal.alocacao.GerenciaAlocacao;
import trabalhoFinal.ui.alocacao.JanelaLocacoes;
import trabalhoFinal.cliente.ControleCliente;
import trabalhoFinal.equipamento.ControleEquipamento;
import trabalhoFinal.ui.equipamento.JanelaEquipamentos;
import trabalhoFinal.ui.cliente.JanelaCliente;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class JanelaMain {
    JFrame janela = new JFrame("Gerenciamento de equipamentos para eventos");
    JButton botaoEquipamento = new JButton("Equipamentos");
    JButton botaoLocacao = new JButton("Locações");
    JButton botaoCliente = new JButton("Clientes");
    JButton botaoSair = new JButton("Sair");
    JPanel painel = new JPanel();
    ControleCliente controllerCli = new ControleCliente();
    ControleEquipamento controllerEq = new ControleEquipamento();
    GerenciaAlocacao controllerLoc = new GerenciaAlocacao(controllerEq);

    public JanelaMain() {
        janela.setSize(500, 400);
        painel.setLayout(new BorderLayout());
        janela.setDefaultCloseOperation(EXIT_ON_CLOSE);
        painel.add(new JLabel("Selecione com qual das operações deseja trabalhar"), BorderLayout.NORTH);
        painel.add(botaoEquipamento, BorderLayout.EAST);
        painel.add(botaoCliente, BorderLayout.CENTER);
        painel.add(botaoLocacao, BorderLayout.WEST);
        painel.add(botaoSair, BorderLayout.SOUTH);
        janela.getContentPane().add(painel);

        botaoCliente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new JanelaCliente(janela, controllerLoc);
                janela.setVisible(false);
            }
        });

        botaoEquipamento.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new JanelaEquipamentos(janela, controllerEq);
                janela.setVisible(false);
            }
        });

        botaoLocacao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new JanelaLocacoes(janela, controllerLoc);
                janela.setVisible(false);
            }
        });

        botaoSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                janela.dispose();
            }
        });

        janela.setLocationRelativeTo(null);
        janela.setVisible(true);
    }
}