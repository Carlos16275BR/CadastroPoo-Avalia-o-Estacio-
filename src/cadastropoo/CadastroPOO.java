package cadastropoo;
/**
 *
 * @author carlo
 */

import model.*;
import java.util.Scanner;

public class CadastroPOO {

    // Repositórios globais usados pelo menu
    static PessoaFisicaRepo   repoFisica   = new PessoaFisicaRepo();
    static PessoaJuridicaRepo repoJuridica = new PessoaJuridicaRepo();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // ==================================================================
        // 1º PROCEDIMENTO – Teste de Base("Para conferir se os dados salvam")
        // ==================================================================
        System.out.println("=== 1º Procedimento: Teste de Persistência ===");

        // --- Pessoas Físicas ---
        PessoaFisicaRepo repo1 = new PessoaFisicaRepo();
        repo1.inserir(new PessoaFisica(1, "Ana",    "11111111111", 25));
        repo1.inserir(new PessoaFisica(2, "Carlos", "22222222222", 52));

        try {
            repo1.persistir("pessoas_fisicas.bin");
            System.out.println("Dados de Pessoa Fisica Armazenados.");
        } catch (Exception e) {
            System.out.println("Erro ao persistir: " + e.getMessage());
        }

        PessoaFisicaRepo repo2 = new PessoaFisicaRepo();
        try {
            repo2.recuperar("pessoas_fisicas.bin");
            System.out.println("Dados de Pessoa Fisica Recuperados.");
        } catch (Exception e) {
            System.out.println("Erro ao recuperar: " + e.getMessage());
        }

        for (PessoaFisica pf : repo2.obterTodos()) {
            pf.exibir();
        }

        // --- Pessoas Jurídicas ---
        PessoaJuridicaRepo repo3 = new PessoaJuridicaRepo();
        repo3.inserir(new PessoaJuridica(3, "XP Vendas",     "33333333333333"));
        repo3.inserir(new PessoaJuridica(4, "XP Logistica", "44444444444444"));

        try {
            repo3.persistir("pessoas_juridicas.bin");
            System.out.println("Dados de Pessoa Juridica Armazenados.");
        } catch (Exception e) {
            System.out.println("Erro ao persistir: " + e.getMessage());
        }

        PessoaJuridicaRepo repo4 = new PessoaJuridicaRepo();
        try {
            repo4.recuperar("pessoas_juridicas.bin");
            System.out.println("Dados de Pessoa Juridica Recuperados.");
        } catch (Exception e) {
            System.out.println("Erro ao recuperar: " + e.getMessage());
        }

        for (PessoaJuridica pj : repo4.obterTodos()) {
            pj.exibir();
        }

        // ============================================================
        // 2º PROCEDIMENTO – Cadastro (menu interativo)
        // ============================================================
        System.out.println("\n=== 2º Procedimento: Cadastro em Modo Texto ===");
        menuPrincipal();
    }

    // ----------------------------------------------------------------
    // Menu principal
    // ----------------------------------------------------------------
    static void menuPrincipal() {
        int opcao;
        do {
            System.out.println("\n==================================");
            System.out.println("1 - Incluir Pessoa");
            System.out.println("2 - Alterar Pessoa");
            System.out.println("3 - Excluir Pessoa");
            System.out.println("4 - Buscar pelo Id");
            System.out.println("5 - Exibir Todos");
            System.out.println("6 - Persistir Dados");
            System.out.println("7 - Recuperar Dados");
            System.out.println("0 - Finalizar Programa");
            System.out.println("==================================");

            opcao = lerInt("");

            switch (opcao) {
                case 1 -> incluir();
                case 2 -> alterar();
                case 3 -> excluir();
                case 4 -> buscarPorId();
                case 5 -> exibirTodos();
                case 6 -> salvar();
                case 7 -> recuperar();
                case 0 -> System.out.println("Programa finalizado.");
                default -> System.out.println("Escolha invalida.");
            }
        } while (opcao != 0);
    }

    // ----------------------------------------------------------------
    // Escolha do tipo: F = Física | J = Jurídica
    // ----------------------------------------------------------------
    static char escolherTipo() {
        System.out.print("F - Pessoa Fisica | J - Pessoa Juridica\n");
        String tipo = sc.nextLine().trim().toUpperCase();
        return tipo.isEmpty() ? ' ' : tipo.charAt(0);
    }

    // ----------------------------------------------------------------
    // 1 – Incluir
    // ----------------------------------------------------------------
    static void incluir() {
        char tipo = escolherTipo();
        if (tipo == 'F') {
            int id = lerInt("Digite o id da pessoa: ");
            System.out.print("Insira os dados...\nNome: ");
            String nome  = sc.nextLine();
            System.out.print("CPF: ");
            String cpf   = sc.nextLine();
            int    idade = lerInt("Idade: ");
            repoFisica.inserir(new PessoaFisica(id, nome, cpf, idade));
            System.out.println("Pessoa Fisica incluida com sucesso.");
        } else if (tipo == 'J') {
            int id = lerInt("Digite o id da pessoa: ");
            System.out.print("Insira os dados...\nNome: ");
            String nome = sc.nextLine();
            System.out.print("CNPJ: ");
            String cnpj = sc.nextLine();
            repoJuridica.inserir(new PessoaJuridica(id, nome, cnpj));
            System.out.println("Pessoa Juridica incluida com sucesso.");
        } else {
            System.out.println("Tipo invalido.");
        }
    }

    // ----------------------------------------------------------------
    // 2 – Alterar
    // ----------------------------------------------------------------
    static void alterar() {
        char tipo = escolherTipo();
        if (tipo == 'F') {
            int id = lerInt("Digite o id da pessoa: ");
            PessoaFisica atual = repoFisica.obter(id);
            if (atual == null) { System.out.println("Id nao encontrado."); return; }
            System.out.println("Dados atuais:");
            atual.exibir();
            System.out.print("Novos dados...\nNome: ");
            String nome  = sc.nextLine();
            System.out.print("CPF: ");
            String cpf   = sc.nextLine();
            int    idade = lerInt("Idade: ");
            repoFisica.alterar(new PessoaFisica(id, nome, cpf, idade));
            System.out.println("Pessoa Fisica alterada com sucesso.");
        } else if (tipo == 'J') {
            int id = lerInt("Digite o id da pessoa: ");
            PessoaJuridica atual = repoJuridica.obter(id);
            if (atual == null) { System.out.println("Id nao encontrado."); return; }
            System.out.println("Dados atuais:");
            atual.exibir();
            System.out.print("Novos dados...\nNome: ");
            String nome = sc.nextLine();
            System.out.print("CNPJ: ");
            String cnpj = sc.nextLine();
            repoJuridica.alterar(new PessoaJuridica(id, nome, cnpj));
            System.out.println("Pessoa Juridica alterada com sucesso.");
        } else {
            System.out.println("Tipo invalido.");
        }
    }

    // ----------------------------------------------------------------
    // 3 – Excluir
    // ----------------------------------------------------------------
    static void excluir() {
        char tipo = escolherTipo();
        int id = lerInt("Digite o id da pessoa: ");
        if (tipo == 'F') {
            repoFisica.excluir(id);
            System.out.println("Pessoa Fisica excluida (se existia).");
        } else if (tipo == 'J') {
            repoJuridica.excluir(id);
            System.out.println("Pessoa Juridica excluida (se existia).");
        } else {
            System.out.println("Tipo invalido.");
        }
    }

    // ----------------------------------------------------------------
    // 4 – Buscar pelo Id
    // ----------------------------------------------------------------
    static void buscarPorId() {
        char tipo = escolherTipo();
        int id = lerInt("Digite o id da pessoa: ");
        if (tipo == 'F') {
            PessoaFisica pf = repoFisica.obter(id);
            if (pf != null) pf.exibir();
            else System.out.println("Pessoa Fisica nao encontrada.");
        } else if (tipo == 'J') {
            PessoaJuridica pj = repoJuridica.obter(id);
            if (pj != null) pj.exibir();
            else System.out.println("Pessoa Juridica nao encontrada.");
        } else {
            System.out.println("Tipo invalido.");
        }
    }

    // ----------------------------------------------------------------
    // 5 – Exibir Todos
    // ----------------------------------------------------------------
    static void exibirTodos() {
        char tipo = escolherTipo();
        if (tipo == 'F') {
            var lista = repoFisica.obterTodos();
            if (lista.isEmpty()) { System.out.println("Nenhuma Pessoa Fisica cadastrada."); return; }
            lista.forEach(PessoaFisica::exibir);
        } else if (tipo == 'J') {
            var lista = repoJuridica.obterTodos();
            if (lista.isEmpty()) { System.out.println("Nenhuma Pessoa Juridica cadastrada."); return; }
            lista.forEach(PessoaJuridica::exibir);
        } else {
            System.out.println("Tipo invalido.");
        }
    }

    // ----------------------------------------------------------------
    // 6 – Persistir (Salvar)
    // ----------------------------------------------------------------
    static void salvar() {
        System.out.print("Digite o prefixo dos arquivos: ");
        String prefixo = sc.nextLine().trim();
        try {
            repoFisica.persistir(prefixo + ".fisica.bin");
            repoJuridica.persistir(prefixo + ".juridica.bin");
            System.out.println("Dados persistidos com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // 7 – Recuperar
    // ----------------------------------------------------------------
    static void recuperar() {
        System.out.print("Digite o prefixo dos arquivos: ");
        String prefixo = sc.nextLine().trim();
        try {
            repoFisica.recuperar(prefixo + ".fisica.bin");
            repoJuridica.recuperar(prefixo + ".juridica.bin");
            System.out.println("Dados recuperados com sucesso.");
        } catch (Exception e) {
            System.out.println("Erro ao recuperar: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // Utilitário: lê inteiro sem quebrar no nextLine()
    // ----------------------------------------------------------------
    static int lerInt(String mensagem) {
        System.out.print(mensagem);
        int valor = sc.nextInt();
        sc.nextLine(); // limpa buffer
        return valor;
    }
}
