package trabalhoFinal.ui.equipamento;

import javax.swing.JOptionPane;
import trabalhoFinal.equipamento.ControleEquipamento;
import trabalhoFinal.equipamento.Equipamento;
import trabalhoFinal.excecoes.CadastroEquipException;
import trabalhoFinal.excecoes.EquipNotFoundException;

public class Pop_upConsultar {
    public void consultar(ControleEquipamento controller) {
        String codigoDigitado = JOptionPane.showInputDialog(
            null, "Digite o código do equipamento: ",
            "Consulta de equipamento", JOptionPane.QUESTION_MESSAGE
        );

        if(codigoDigitado == null || codigoDigitado.trim().isEmpty()) {     //verifica se clicou em cancelar ou no X
            return;
        }

        try {
            int cod = Integer.parseInt(codigoDigitado.trim());          //passa para inteiro
            Equipamento resultado = controller.encontraEquipamento(cod);

            JOptionPane.showMessageDialog(
                    null, "Equipamento encontrado: " + resultado,
                    "Consulta", JOptionPane.INFORMATION_MESSAGE
            );
        } catch (EquipNotFoundException e)
        {
            JOptionPane.showMessageDialog(
                    null, e.getMessage(),
                    "Equipamento não encontrado", JOptionPane.ERROR_MESSAGE
            );
        } catch (CadastroEquipException e)
        {
            JOptionPane.showMessageDialog(
                    null, e.getMessage(),
                    "Lista Vazia", JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
