package trabalhoFinal.equipamento;

import trabalhoFinal.excecoes.CadastroEquipException;
import trabalhoFinal.excecoes.EquipIdDuplicadoException;
import trabalhoFinal.excecoes.EquipNotFoundException;

import java.util.ArrayList;

public class ControleEquipamento {
    private ArrayList<Equipamento> equipamentos;

    //CONSTRUTORES
    public ControleEquipamento (ArrayList<Equipamento> q)
    {
        if (q != null)
            this.equipamentos = q;
        else
            this.equipamentos = new ArrayList<Equipamento>();
    }

    public ControleEquipamento() { this(null); }

    //MÉTODOS
    //getter
    public ArrayList<Equipamento> getEquipamentos() { return this.equipamentos; }

    //base
    public void addEquipamento(Equipamento q)
        throws EquipIdDuplicadoException
    {
        if(!equipamentos.isEmpty())
        {
            for(Equipamento e : equipamentos)
            {
                if(e.getCodID() == q.getCodID())
                    throw new EquipIdDuplicadoException(
                            "Já existe um equipamento cadastrado com o ID " + q.getCodID() + "."
                    );
            }
        }

        this.equipamentos.add(q);
    }

    public void listarEquipamentos()
    {
        System.out.println("EQUIPAMENTOS PARA ALOCAÇÃO");
        System.out.println("======================================================");
        for (Equipamento e : this.equipamentos)
            System.out.println(e);
        System.out.println("======================================================");
    }

    public void equipDisponivel() {
        System.out.println("EQUIPAMENTOS DISPONÍVEIS PARA ALOCAÇÃO");
        System.out.println("======================================================");
        for (Equipamento e : this.equipamentos)
            if (e.isDisponivel())
                System.out.println(e);
        System.out.println("======================================================");
    }

    public Equipamento encontraEquipamento(int cod)
            throws CadastroEquipException
    {
        if(this.equipamentos.isEmpty())
            throw new CadastroEquipException("A lista de Cadastro de Equipamentos está vazia!\nCadastrar Equipamentos na lista");

        for(Equipamento eq:equipamentos) {
            if(eq.getCodID() == cod) {
                return eq;
            }
        }

        throw new EquipNotFoundException("Equipamento não foi encontrado na lista de cadastro da empresa\n");
    }
}


