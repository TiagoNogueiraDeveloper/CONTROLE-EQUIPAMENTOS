package edu.ifsp.infraasset.ui;

import edu.ifsp.infraasset.model.Computador;
import edu.ifsp.infraasset.model.Equipamento;
import edu.ifsp.infraasset.model.Laboratorio;
import edu.ifsp.infraasset.model.Projetor;
import edu.ifsp.infraasset.model.StatusManutencao;
import edu.ifsp.infraasset.report.FormatadorCSV;
import edu.ifsp.infraasset.report.FormatadorHTML;
import edu.ifsp.infraasset.report.FormatadorRelatorio;
import edu.ifsp.infraasset.service.Inventario;
import java.time.Year;
import java.util.List;
import java.util.Scanner;

public class MenuTerminal {
    // Somente a UI lê o teclado e imprime mensagens no terminal.
    private Inventario inventario;
    private Scanner entrada = new Scanner(System.in);

    public MenuTerminal(Inventario inventario) {
        this.inventario = inventario;
    }

    public void iniciar() {
        int opcao;
        do {
            System.out.println("\n=== InfraAsset ===");
            System.out.println("1. Cadastrar laboratório");
            System.out.println("2. Listar laboratórios");
            System.out.println("3. Cadastrar equipamento");
            System.out.println("4. Buscar equipamento por código");
            System.out.println("5. Remover equipamento");
            System.out.println("6. Atualizar status de manutenção");
            System.out.println("7. Gerar relatório");
            System.out.println("0. Sair");
            opcao = lerInteiro("Opção: ");
            switch (opcao) {
                case 1: cadastrarLaboratorio(); break;
                case 2: listarLaboratorios(); break;
                case 3: cadastrarEquipamento(); break;
                case 4: buscarEquipamento(); break;
                case 5: removerEquipamento(); break;
                case 6: atualizarStatus(); break;
                case 7: gerarRelatorio(); break;
                case 0: System.out.println("Sistema encerrado."); break;
                default: System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return entrada.nextLine().trim();
    }

    private int lerInteiro(String mensagem) {
        return Integer.parseInt(lerTexto(mensagem));
    }

    private void cadastrarLaboratorio() {
        String nome = lerTexto("Nome do laboratório: ");
        if (inventario.adicionarLaboratorio(nome)) {
            System.out.println("Laboratório cadastrado.");
        } else {
            System.out.println("Cadastro recusado: nome vazio, já existente ou limite de "
                    + Inventario.MAX_LABORATORIOS + " laboratórios atingido.");
        }
    }

    private void listarLaboratorios() {
        List<Laboratorio> laboratorios = inventario.listarLaboratorios();
        if (laboratorios.isEmpty()) {
            System.out.println("Nenhum laboratório cadastrado.");
        }
        for (Laboratorio laboratorio : laboratorios) {
            System.out.println(laboratorio.getNome() + " - "
                    + laboratorio.listarEquipamentos().size() + " equipamento(s)");
        }
    }

    private void cadastrarEquipamento() {
        String laboratorio = lerTexto("Nome do laboratório: ");
        if (inventario.buscarLaboratorio(laboratorio) == null) {
            System.out.println("Laboratório não encontrado.");
            return;
        }
        int tipo = lerInteiro("Tipo (1 = Computador, 2 = Projetor): ");
        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo inválido.");
            return;
        }
        String codigo = lerTexto("Código de patrimônio: ");
        String descricao = lerTexto("Descrição: ");
        while (descricao.contains(";")) {
            System.out.println("A descrição não pode conter ponto e vírgula (;).");
            descricao = lerTexto("Descrição: ");
        }
        double valor = Double.parseDouble(lerTexto("Valor (use ponto para decimais): "));
        int ano = lerInteiro("Ano de aquisição: ");
        Equipamento equipamento;
        if (tipo == 1) {
            String processador = lerTexto("Processador: ");
            int memoria = lerInteiro("Memória em GB: ");
            equipamento = new Computador(codigo, descricao, valor, ano, processador, memoria);
        } else {
            String resolucao = lerTexto("Resolução máxima: ");
            int wifi = lerInteiro("Conexão Wi-Fi (1 = Sim, 2 = Não): ");
            if (wifi != 1 && wifi != 2) {
                System.out.println("Opção de Wi-Fi inválida.");
                return;
            }
            equipamento = new Projetor(codigo, descricao, valor, ano, resolucao, wifi == 1);
        }
        if (inventario.adicionarEquipamento(laboratorio, equipamento)) {
            System.out.println("Equipamento cadastrado.");
        } else {
            System.out.println("Cadastro recusado: código duplicado, código/descrição vazios ou valor não positivo.");
        }
    }

    private void buscarEquipamento() {
        Equipamento e = inventario.buscarEquipamento(lerTexto("Código de patrimônio: "));
        if (e == null) {
            System.out.println("Equipamento não encontrado.");
            return;
        }
        System.out.println("Categoria: " + e.getCategoria());
        System.out.println("Código: " + e.getCodigoPatrimonio());
        System.out.println("Descrição: " + e.getDescricao());
        System.out.printf("Valor: %.2f%n", e.getValor());
        System.out.println("Ano de aquisição: " + e.getAnoAquisicao());
        System.out.println("Status: " + e.getStatusManutencao().getDescricao());
        System.out.printf("Depreciação anual: %.2f%n", e.calcularDepreciacaoAnual());
        System.out.printf("Valor atual: %.2f%n", e.valorAtual(Year.now().getValue()));
    }

    private void removerEquipamento() {
        String codigo = lerTexto("Código de patrimônio: ");
        if (inventario.removerEquipamento(codigo)) {
            System.out.println("Equipamento removido.");
        } else {
            System.out.println("Equipamento não encontrado.");
        }
    }

    private StatusManutencao escolherStatus() {
        StatusManutencao[] opcoes = StatusManutencao.values();
        for (int i = 0; i < opcoes.length; i++) {
            System.out.println((i + 1) + ". " + opcoes[i].getDescricao());
        }
        int opcao = lerInteiro("Status: ");
        if (opcao < 1 || opcao > opcoes.length) {
            System.out.println("Status inválido.");
            return null;
        }
        return opcoes[opcao - 1];
    }

    private void atualizarStatus() {
        Equipamento equipamento = inventario.buscarEquipamento(lerTexto("Código de patrimônio: "));
        if (equipamento == null) {
            System.out.println("Equipamento não encontrado.");
            return;
        }
        StatusManutencao status = escolherStatus();
        if (status != null) {
            equipamento.atualizarStatus(status);
            System.out.println("Status atualizado.");
        }
    }

    private void gerarRelatorio() {
        // O inventário seleciona os dados antes da escolha do formato.
        System.out.println("1. Todos os equipamentos\n2. Por categoria\n3. Por status");
        int escopo = lerInteiro("Escopo: ");
        List<Equipamento> equipamentos;
        if (escopo == 1) {
            equipamentos = inventario.listarEquipamentos();
        } else if (escopo == 2) {
            int categoria = lerInteiro("Categoria (1 = Computador, 2 = Projetor): ");
            if (categoria != 1 && categoria != 2) {
                System.out.println("Categoria inválida.");
                return;
            }
            equipamentos = inventario.filtrarPorCategoria(categoria == 1 ? "Computador" : "Projetor");
        } else if (escopo == 3) {
            StatusManutencao status = escolherStatus();
            if (status == null) {
                return;
            }
            equipamentos = inventario.filtrarPorStatus(status);
        } else {
            System.out.println("Escopo inválido.");
            return;
        }
        if (equipamentos.isEmpty()) {
            System.out.println("Nenhum equipamento encontrado para o relatório.");
            return;
        }
        int formato = lerInteiro("Formato (1 = CSV, 2 = HTML): ");
        // A variável usa a interface para aceitar qualquer um dos dois formatadores.
        FormatadorRelatorio formatador;
        if (formato == 1) {
            formatador = new FormatadorCSV();
        } else if (formato == 2) {
            formatador = new FormatadorHTML();
        } else {
            System.out.println("Formato inválido.");
            return;
        }
        // A mesma chamada executa a implementação escolhida pelo usuário.
        System.out.println(formatador.formatar(equipamentos));
    }
}
