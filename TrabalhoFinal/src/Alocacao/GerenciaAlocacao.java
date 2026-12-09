package Alocacao;

import CadastraEquipamentos.ControleEquipamento;
import CadastraCliente.*;
import Equipamentos.Equipamento;
import Excecoes.*;


import java.util.ArrayList;


public class GerenciaAlocacao {
    private ArrayList<Alocacao> listAlocacoes;
    private ControleEquipamento cadEquip;


    //CONSTRUTOR
    public GerenciaAlocacao(ControleEquipamento cadastro) {
        this.listAlocacoes = new ArrayList<Alocacao>();
        this.cadEquip = cadastro;
    }

    //MÉTODOS
    public void cadastroCliente(Cliente c)
        throws CadastroClienteException
    {
        //Colocar excessão caso coloque um nome já cadastrado
        for (Alocacao l : this.listAlocacoes)
        {
            if(l.getClient().getNome().equals(c.getNome()))
                throw new CadastroClienteException("Nome já registrado");
            if(l.getClient().getCpf().equals(c.getCpf()))
                throw new CadastroClienteException("CPF já registrado");
            if(l.getClient().getEmail().equals(c.getEmail()))
                throw new CadastroClienteException("e-mail já registrado");
            if(l.getClient().getTelefone().equals(c.getTelefone()))
                throw new CadastroClienteException("Telefone já registrado");
        }

        Alocacao rent = new Alocacao(c);

        this.listAlocacoes.add(rent);
    }

    public void alocarEquip(String nome, int dias, int id)
        throws GerenciamentoException
    {

        Alocacao rent = this.buscaCliente(nome);
        Equipamento gear = this.cadEquip.encontraEquipamento(id);
        AlocEquip equip;
        try {
            equip = rent.buscaAlocEquip(id);
        } catch (CadastroAlocEquipException e) {
            equip = null;
        }


        if (gear.isDisponivel())
        {
            //exceção caso o equip não foi cadastrado ou não está disponivel
            if (equip == null) {
                //exceção caso o equip já foi alocado pelo cliente
                equip = new AlocEquip(gear, dias);
                gear.setDisponivel(false);
                rent.getEquipAlocated().add(equip);
            } else
                throw new EquipIsNotAvailableException("O equipamento já está na lista de alocações do cliente");
        } else
            throw new EquipIsNotAvailableException("Equipamento não está disponivel para alocação");

        rent.addHistorico(equip.getDataAloc() + "      ALOCAÇÃO EQUIPAMENTO ID: " + equip.getEquip().getCodID() + "\n");
    }

    public Alocacao buscaCliente(String nome)
            throws GerenciamentoException
    {
        if (this.listAlocacoes.isEmpty())
            throw new CadastroAlocacaoException("Lista de alocações vazia!\nCadastrar alocação");

        for (Alocacao l : listAlocacoes)
            if (l.getClient().getNome().equals(nome))
                return l;

        throw new ClienteNotFoundException("O Cliente não foi encontrado\n");
    }

    public double valorEquip(String nome, int ID)
        throws GerenciamentoException
    {
        Alocacao rent = this.buscaCliente(nome);
        AlocEquip equip = rent.buscaAlocEquip(ID);

        if (equip != null)
            return equip.getEquip().valorLocacao(equip.getDiasDeAloc());
        else
            throw new EquipIsNotAvailableException("Equipamento não encontrado/alocado na lista do cliente");

    }

    public void mostraTotal(String nome)
            throws GerenciamentoException
    {
        Alocacao rent = this.buscaCliente(nome);
        double total = 0;
        boolean estaVazio = false;

        try {
            total = valorTotal(nome);
        } catch (CadastroAlocEquipException e)
        {
            estaVazio = true;
        }

        double subtototal = total;

        System.out.println("CLIENTE:\n" + rent.getClient());

        System.out.println("EQUIPAMENTOS ALOCODOS:\n");


        if (estaVazio) {
            System.out.println("** VAZIO **\n");
        } else {
            for (AlocEquip l : rent.getEquipAlocated()) {
                //joga as mesmas exceções do método valorEquip
                double valor = this.valorEquip(nome, l.getEquip().getCodID());
                System.out.println(l);
                System.out.printf("VALOR: R$%.2f\n", valor);

                if (l.estaAtrasado()) {
                    double multa = this.multa(nome, l.getEquip().getCodID());
                    System.out.printf("MULTA: R$%.2f\n", multa);
                    valor += multa;
                    total += multa;
                    System.out.printf("VALOR + MULTA: R$%.2f\n", valor);
                }
            }

            System.out.printf("SUBTOTAL: R$%.2f\n", subtototal);
            System.out.printf("TOTAL: R$%.2f\n", total);

        }
    }

    public double valorTotal(String nome)
            throws GerenciamentoException
    {
        Alocacao rent = this.buscaCliente(nome);
        double total = 0;

        if (rent.getEquipAlocated().isEmpty())
            throw new CadastroAlocEquipException("Lista de equipamentos alocados do cliente VAZIA");
        else
            for (AlocEquip l : rent.getEquipAlocated()) {
                double valor = this.valorEquip(nome, l.getEquip().getCodID());
                total += valor;
            }

        return total;
    }

    public double multa(String nome, int ID)
            throws GerenciamentoException
    {
        Alocacao rent = this.buscaCliente(nome);
        AlocEquip equip = rent.buscaAlocEquip(ID);
        double multaEquip = 0;


        if (equip.estaAtrasado())
            //Multa = (Dias Atrasados * 0.005)*Preço a ser pago pela alocação
            multaEquip = (0.005 * equip.getDiasAtrasados()) * this.valorEquip(nome, ID);


        return multaEquip;
    }

    public void devolucao(String nome, int ID)
        throws GerenciamentoException
    {
        Alocacao rent = this.buscaCliente(nome);

        //se id < 0, devolução de tudo que foi alocado pelo cliente
        if (ID < 0) {
            double total = this.valorTotal(nome);

            for (AlocEquip l : rent.getEquipAlocated()) {
                this.cadEquip.encontraEquipamento(l.getEquip().getCodID()).setDisponivel(true);
                if (l.estaAtrasado())
                    System.out.println("ID: " + l.getEquip().getCodID() + ". Item devolvido com atraso." +
                            " Multa de R$"+ this.multa(rent.getClient().getNome(), l.getEquip().getCodID()) +" acrecesntada ao pagamento");

                rent.addHistorico(l.getDataAloc() + "      DEVOLUÇÃO EQUIPAMENTO ID: " + l.getEquip().getCodID() + "\n");
            }
            rent.getEquipAlocated().clear();
        }
        else {
            AlocEquip equip = rent.buscaAlocEquip(ID);

            this.cadEquip.encontraEquipamento(equip.getEquip().getCodID()).setDisponivel(true);

            if(equip.estaAtrasado())
                System.out.println("ID: " + equip.getEquip().getCodID() + ". Item devolvido com atraso." +
                        " Multa de R$"+ this.multa(rent.getClient().getNome(), equip.getEquip().getCodID()) +"  acrecesntada ao pagamento");

            rent.addHistorico(equip.getDataAloc() + "      DEVOLUÇÃO EQUIPAMENTO ID: " + equip.getEquip().getCodID() + "\n");

            rent.getEquipAlocated().remove(equip);
        }

        System.out.println("Itens devolvidos com sucesso!!");

    }

    public void historicoCliente(String nome)
            throws GerenciamentoException
    {
        Alocacao rent = this.buscaCliente(nome);

        if(rent == null) {
            throw new ClienteNotFoundException("\nEsse cliente não está cadastrado.\n");
        }
        else {
            System.out.println("HISTÓRICO\nCLIENTE: " + rent.getClient().getNome() + "\n");
            System.out.println(rent.getHistorico());
        }
    }

    public void locacoesAtivas()
    {
        for (Alocacao al : listAlocacoes)
            if(!al.getEquipAlocated().isEmpty())
                System.out.println(al);

    }

}



