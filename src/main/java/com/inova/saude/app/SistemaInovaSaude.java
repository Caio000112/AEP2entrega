package com.inova.saude.app;

import com.inova.saude.model.InformacaoSaude;
import com.inova.saude.model.ServicoLocal;
import com.inova.saude.dao.InformacaoSaudeDAO;
import com.inova.saude.dao.ServicoLocalDAO;
import com.inova.saude.dao.ConexaoBD;

import java.util.List;
import java.util.Scanner;

public class SistemaInovaSaude {

    private static final Scanner scanner = new Scanner(System.in);
    private static final InformacaoSaudeDAO infoDAO = new InformacaoSaudeDAO();
    private static final ServicoLocalDAO servicoDAO = new ServicoLocalDAO();

    public static void main(String[] args) {
        System.out.println("--- Sistema InovaSaúde Bot (CRUD) ---");

        try {
            ConexaoBD.getInstance().getConnection();
            System.out.println("[SUCESSO] Configuração de Conexão OK.");
        } catch (Exception e) {
            System.out.println("[ERRO] Falha na configuração de conexão. Verifique o driver JDBC e as credenciais em ConexaoBD.java.");
            System.out.println("Detalhes: " + e.getMessage());
            return;
        }

        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    menuInformacaoSaude();
                    break;
                case 2:
                    menuServicoLocal();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);
    }

    private static void exibirMenuPrincipal() {
        System.out.println("\n--- Menu Principal ---");
        System.out.println("1. Gerenciar Informações de Saúde");
        System.out.println("2. Gerenciar Serviços Locais");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void menuInformacaoSaude() {
        int opcao;
        do {
            System.out.println("\n--- Informações de Saúde (CRUD) ---");
            System.out.println("1. Cadastrar Nova Informação");
            System.out.println("2. Listar Todas as Informações");
            System.out.println("3. Buscar por Tópico");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    cadastrarInformacaoSaude();
                    break;
                case 2:
                    listarInformacoesSaude();
                    break;
                case 3:
                    buscarInformacaoSaudePorTopico();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void cadastrarInformacaoSaude() {
        System.out.println("\n--- Cadastro de Informação de Saúde ---");
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Conteúdo: ");
        String conteudo = scanner.nextLine();
        System.out.print("Tópico (Ex: Dengue, Vacinação): ");
        String topico = scanner.nextLine();

        InformacaoSaude info = new InformacaoSaude(titulo, conteudo, topico);
        infoDAO.salvar(info);
        System.out.println("Informação cadastrada com ID: " + info.getId());
    }

    private static void listarInformacoesSaude() {
        System.out.println("\n--- Lista de Informações de Saúde ---");
        List<InformacaoSaude> lista = infoDAO.buscarTodos();
        if (lista.isEmpty()) {
            System.out.println("Nenhuma informação cadastrada.");
        } else {
            lista.forEach(System.out::println);
        }
    }

    private static void buscarInformacaoSaudePorTopico() {
        System.out.println("\n--- Busca por Tópico ---");
        System.out.print("Digite o tópico para busca: ");
        String topico = scanner.nextLine();

        List<InformacaoSaude> lista = infoDAO.buscarPorTopico(topico);
        if (lista.isEmpty()) {
            System.out.println("Nenhuma informação encontrada para o tópico '" + topico + "'.");
        } else {
            lista.forEach(System.out::println);
        }
    }

    private static void menuServicoLocal() {
        int opcao;
        do {
            System.out.println("\n--- Serviços Locais (CRUD) ---");
            System.out.println("1. Cadastrar Novo Serviço");
            System.out.println("2. Listar Todos os Serviços");
            System.out.println("3. Buscar por Tipo de Serviço");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    cadastrarServicoLocal();
                    break;
                case 2:
                    listarServicosLocais();
                    break;
                case 3:
                    buscarServicoLocalPorTipo();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void cadastrarServicoLocal() {
        System.out.println("\n--- Cadastro de Serviço Local ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Tipo de Serviço (Ex: Hospital, Posto de Saúde): ");
        String tipoServico = scanner.nextLine();

        ServicoLocal servico = new ServicoLocal(nome, endereco, telefone, tipoServico);
        servicoDAO.salvar(servico);
        System.out.println("Serviço cadastrado com ID: " + servico.getId());
    }

    private static void listarServicosLocais() {
        System.out.println("\n--- Lista de Serviços Locais ---");
        List<ServicoLocal> lista = servicoDAO.buscarTodos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum serviço cadastrado.");
        } else {
            lista.forEach(System.out::println);
        }
    }

    private static void buscarServicoLocalPorTipo() {
        System.out.println("\n--- Busca por Tipo de Serviço ---");
        System.out.print("Digite o tipo para busca: ");
        String tipo = scanner.nextLine();

        List<ServicoLocal> lista = servicoDAO.buscarPorTipo(tipo);
        if (lista.isEmpty()) {
            System.out.println("Nenhum serviço encontrado para o tipo '" + tipo + "'.");
        } else {
            lista.forEach(System.out::println);
        }
    }
}
