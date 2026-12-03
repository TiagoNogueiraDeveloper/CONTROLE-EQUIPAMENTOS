package edu.ifsp.infraasset.service;

import edu.ifsp.infraasset.model.Equipamento;
import edu.ifsp.infraasset.model.Laboratorio;
import edu.ifsp.infraasset.model.StatusManutencao;
import java.util.ArrayList;
import java.util.List;

public class Inventario {
    public static final int MAX_LABORATORIOS = 5;
    private List<Laboratorio> laboratorios = new ArrayList<>();

    public boolean adicionarLaboratorio(String nome) {
        if (nome == null || nome.trim().isEmpty()
                || laboratorios.size() >= MAX_LABORATORIOS
                || buscarLaboratorio(nome) != null) {
            return false;
        }
        laboratorios.add(new Laboratorio(nome.trim()));
        return true;
    }

    public Laboratorio buscarLaboratorio(String nome) {
        if (nome == null) {
            return null;
        }
        for (Laboratorio laboratorio : laboratorios) {
            if (laboratorio.getNome().equals(nome.trim())) {
                return laboratorio;
            }
        }
        return null;
    }

    public List<Laboratorio> listarLaboratorios() {
        return new ArrayList<>(laboratorios);
    }

    public boolean adicionarEquipamento(String nomeLaboratorio, Equipamento e) {
        // Valida os dados e impede códigos repetidos em qualquer laboratório.
        if (e == null || e.getCodigoPatrimonio() == null
                || e.getCodigoPatrimonio().trim().isEmpty()
                || e.getDescricao() == null || e.getDescricao().trim().isEmpty()
                || e.getValor() <= 0 || buscarEquipamento(e.getCodigoPatrimonio()) != null) {
            return false;
        }
        Laboratorio laboratorio = buscarLaboratorio(nomeLaboratorio);
        if (laboratorio == null) {
            return false;
        }
        return laboratorio.adicionar(e);
    }

    public Equipamento buscarEquipamento(String codigo) {
        // A busca percorre todos os laboratórios do inventário.
        for (Laboratorio laboratorio : laboratorios) {
            Equipamento equipamento = laboratorio.buscar(codigo);
            if (equipamento != null) {
                return equipamento;
            }
        }
        return null;
    }

    public boolean removerEquipamento(String codigo) {
        for (Laboratorio laboratorio : laboratorios) {
            if (laboratorio.remover(codigo) != null) {
                return true;
            }
        }
        return false;
    }

    public List<Equipamento> listarEquipamentos() {
        List<Equipamento> equipamentos = new ArrayList<>();
        for (Laboratorio laboratorio : laboratorios) {
            equipamentos.addAll(laboratorio.listarEquipamentos());
        }
        return equipamentos;
    }

    public List<Equipamento> filtrarPorStatus(StatusManutencao status) {
        // O filtro cria uma lista com referências aos equipamentos encontrados.
        List<Equipamento> encontrados = new ArrayList<>();
        for (Equipamento equipamento : listarEquipamentos()) {
            if (equipamento.getStatusManutencao() == status) {
                encontrados.add(equipamento);
            }
        }
        return encontrados;
    }

    public List<Equipamento> filtrarPorCategoria(String categoria) {
        List<Equipamento> encontrados = new ArrayList<>();
        if (categoria == null) {
            return encontrados;
        }
        for (Equipamento equipamento : listarEquipamentos()) {
            if (equipamento.getCategoria().equalsIgnoreCase(categoria.trim())) {
                encontrados.add(equipamento);
            }
        }
        return encontrados;
    }
}
