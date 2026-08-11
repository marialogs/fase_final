import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static Loja loja = new Loja();

    public static void main(String[] args) {
        Gerente gerenteInicial = new Gerente(1, "Administrador", "000.000.000-00", 5000, "admin123", "Diretoria", 0);
        loja.adicionarFuncionario(gerenteInicial);

        int opcao;

        do {
            exibirMenuInicial();
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    acessarSistema();
                    break;
                case 2:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 2);

        scanner.close();
    }

    private static void exibirMenuInicial() {
        System.out.println("\n========================================");
        System.out.println("             LOJA JAVAVEIRA");
        System.out.println("========================================");
        System.out.println("1 - Acessar Sistema");
        System.out.println("2 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void acessarSistema() {
        System.out.println("\n1 - Gerente");
        System.out.println("2 - Operador de Caixa");
        System.out.println("3 - Voltar");
        System.out.print("Escolha uma opção: ");
        int opcao = Integer.parseInt(scanner.nextLine());

        switch (opcao) {
            case 1:
                loginGerente();
                break;
            case 2:
                loginOperador();
                break;
            case 3:
                return;
            default:
                System.out.println("Opção inválida!");
        }
    }

    private static void loginGerente() {
        Funcionario funcionario = realizarLogin();

        if (funcionario == null) {
            return;
        }

        if (!(funcionario instanceof Gerente)) {
            System.out.println("Esse funcionário não é um Gerente.");
            return;
        }

        menuGerente((Gerente) funcionario);
    }

    private static void loginOperador() {
        Funcionario funcionario = realizarLogin();

        if (funcionario == null) {
            return;
        }

        if (!(funcionario instanceof OperadorCaixa)) {
            System.out.println("Esse funcionário não é um Operador de Caixa.");
            return;
        }

        menuOperador((OperadorCaixa) funcionario);
    }

    private static Funcionario realizarLogin() {
        System.out.print("\nID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        Funcionario funcionario = loja.autenticar(id, senha);

        if (funcionario == null) {
            System.out.println("ID ou senha inválidos.");
        }

        return funcionario;
    }

    private static void menuGerente(Gerente gerente) {
        int opcao;

        do {
            System.out.println("\n===== MENU GERENTE =====");
            System.out.println("Olá, " + gerente.getNome() + "!");
            System.out.println("1 - Cadastrar Funcionário");
            System.out.println("2 - Alterar Funcionário");
            System.out.println("3 - Listar Funcionários");
            System.out.println("4 - Gerar Relatório de Vendas");
            System.out.println("5 - Voltar");
            System.out.print("Escolha uma opção: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    cadastrarFuncionario();
                    break;
                case 2:
                    alterarFuncionario();
                    break;
                case 3:
                    System.out.println("\n=== Lista de Funcionários ===");
                    loja.listarFuncionarios();
                    break;
                case 4:
                    loja.gerarRelatorioVendas();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 5);
    }

    private static void cadastrarFuncionario() {
        System.out.println("\n1 - Gerente");
        System.out.println("2 - Operador de Caixa");
        System.out.print("Escolha o tipo de funcionário: ");
        int tipo = Integer.parseInt(scanner.nextLine());

        if (tipo == 1) {
            cadastrarGerente();
        } else if (tipo == 2) {
            cadastrarOperadorCaixa();
        } else {
            System.out.println("Opção inválida!");
        }
    }

    private static void cadastrarGerente() {
        System.out.println("\n=== Cadastro de Gerente ===");

        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Salário: ");
        double salario = Double.parseDouble(scanner.nextLine().replace(",", "."));

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        System.out.print("Setor: ");
        String setor = scanner.nextLine();

        System.out.print("Bônus: ");
        double bonus = Double.parseDouble(scanner.nextLine().replace(",", "."));

        Gerente gerente = new Gerente(id, nome, cpf, salario, senha, setor, bonus);
        loja.adicionarFuncionario(gerente);
    }

    private static void cadastrarOperadorCaixa() {
        System.out.println("\n=== Cadastro de Operador de Caixa ===");

        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Salário: ");
        double salario = Double.parseDouble(scanner.nextLine().replace(",", "."));

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        System.out.print("Número do caixa: ");
        int numeroCaixa = Integer.parseInt(scanner.nextLine());

        OperadorCaixa operador = new OperadorCaixa(id, nome, cpf, salario, senha, numeroCaixa);
        loja.adicionarFuncionario(operador);
    }

    private static void alterarFuncionario() {
        System.out.println("\n=== Alterar Funcionário ===");
        System.out.print("ID do funcionário: ");
        int id = Integer.parseInt(scanner.nextLine());

        Funcionario funcionario = loja.buscarFuncionarioPorId(id);

        if (funcionario == null) {
            System.out.println("Funcionário não encontrado.");
            return;
        }

        System.out.println("Dados atuais:");
        funcionario.mostrarDados();

        System.out.print("Novo nome (deixe vazio para manter): ");
        String nome = scanner.nextLine();
        if (!nome.isBlank()) {
            funcionario.setNome(nome);
        }

        System.out.print("Novo CPF (deixe vazio para manter): ");
        String cpf = scanner.nextLine();
        if (!cpf.isBlank()) {
            funcionario.setCpf(cpf);
        }

        System.out.print("Novo salário (deixe vazio para manter): ");
        String salarioTexto = scanner.nextLine();
        if (!salarioTexto.isBlank()) {
            funcionario.setSalario(Double.parseDouble(salarioTexto.replace(",", ".")));
        }

        System.out.print("Nova senha (deixe vazio para manter): ");
        String senha = scanner.nextLine();
        if (!senha.isBlank()) {
            funcionario.setSenha(senha);
        }

        if (funcionario instanceof Gerente) {
            Gerente gerente = (Gerente) funcionario;

            System.out.print("Novo setor (deixe vazio para manter): ");
            String setor = scanner.nextLine();
            if (!setor.isBlank()) {
                gerente.setSetor(setor);
            }

            System.out.print("Novo bônus (deixe vazio para manter): ");
            String bonusTexto = scanner.nextLine();
            if (!bonusTexto.isBlank()) {
                gerente.setBonus(Double.parseDouble(bonusTexto.replace(",", ".")));
            }
        }

        if (funcionario instanceof OperadorCaixa) {
            OperadorCaixa operador = (OperadorCaixa) funcionario;

            System.out.print("Novo número do caixa (deixe vazio para manter): ");
            String numeroCaixaTexto = scanner.nextLine();
            if (!numeroCaixaTexto.isBlank()) {
                operador.setNumeroCaixa(Integer.parseInt(numeroCaixaTexto));
            }
        }

        System.out.println("Funcionário atualizado com sucesso!");
    }

    private static void menuOperador(OperadorCaixa operador) {
        int opcao;

        do {
            System.out.println("\n===== MENU OPERADOR DE CAIXA =====");
            System.out.println("Olá, " + operador.getNome() + "!");
            System.out.println("Status do caixa: " + operador.getStatusCaixa());
            System.out.println("1 - Abrir Caixa");
            System.out.println("2 - Fechar Caixa");
            System.out.println("3 - Realizar Pagamento");
            System.out.println("4 - Listar Pagamentos");
            System.out.println("5 - Voltar");
            System.out.print("Escolha uma opção: ");
            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    operador.abrirCaixa();
                    break;
                case 2:
                    operador.fecharCaixa();
                    break;
                case 3:
                    realizarPagamento(operador);
                    break;
                case 4:
                    System.out.println("\n=== Lista de Pagamentos ===");
                    loja.listarPagamentos();
                    break;
                case 5:
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 5);
    }

    private static void realizarPagamento(OperadorCaixa operador) {
        if (!operador.getStatusCaixa().equals("ABERTO")) {
            System.out.println("O caixa está fechado. Abra o caixa antes de realizar pagamentos.");
            return;
        }

        System.out.println("\n===== FORMA DE PAGAMENTO =====");
        System.out.println("1 - PIX");
        System.out.println("2 - Boleto");
        System.out.println("3 - Cartão");
        System.out.print("Escolha uma opção: ");
        int opcao = Integer.parseInt(scanner.nextLine());

        System.out.print("Valor da compra: R$ ");
        double valor = Double.parseDouble(scanner.nextLine().replace(",", "."));
        int numero = loja.gerarNumeroPagamento();

        Pagamento pagamento = null;

        switch (opcao) {
            case 1:
                pagamento = criarPix(numero, valor);
                break;
            case 2:
                pagamento = criarBoleto(numero, valor);
                break;
            case 3:
                pagamento = criarCartao(numero, valor);
                break;
            default:
                System.out.println("Opção inválida!");
                return;
        }

        if (pagamento == null) {
            return;
        }

        pagamento.realizarPagamento();
        loja.adicionarPagamento(pagamento);
        pagamento.mostrarPagamento();
    }

    private static Pagamento criarPix(int numero, double valor) {
        System.out.print("Chave PIX: ");
        String chavePix = scanner.nextLine();
        return new Pix(numero, valor, chavePix);
    }

    private static Pagamento criarBoleto(int numero, double valor) {
        System.out.print("Código de barras: ");
        String codigoBarras = scanner.nextLine();
        return new Boleto(numero, valor, codigoBarras);
    }

    private static Pagamento criarCartao(int numero, double valor) {
        System.out.println("\n===== TIPO DE CARTÃO =====");
        System.out.println("1 - Débito");
        System.out.println("2 - Crédito");
        System.out.print("Escolha uma opção: ");
        int tipo = Integer.parseInt(scanner.nextLine());

        System.out.print("Número do cartão: ");
        String numeroCartao = scanner.nextLine();

        System.out.print("Nome do titular: ");
        String nomeTitular = scanner.nextLine();

        System.out.print("Bandeira: ");
        String bandeira = scanner.nextLine();

        System.out.print("CVV: ");
        String cvv = scanner.nextLine();

        if (tipo == 1) {
            System.out.print("Saldo disponível no cartão: R$ ");
            double saldoDisponivel = Double.parseDouble(scanner.nextLine().replace(",", "."));

            System.out.print("Senha do cartão: ");
            String senha = scanner.nextLine();

            return new CartaoDebito(numero, valor, numeroCartao, nomeTitular, bandeira, cvv, saldoDisponivel, senha);
        }

        if (tipo == 2) {
            System.out.print("Limite disponível no cartão: R$ ");
            double limiteDisponivel = Double.parseDouble(scanner.nextLine().replace(",", "."));

            System.out.print("Deseja parcelar a compra? (S/N): ");
            String respostaParcelado = scanner.nextLine();

            if (respostaParcelado.equalsIgnoreCase("S")) {
                System.out.print("Quantidade de parcelas: ");
                int parcelas = Integer.parseInt(scanner.nextLine());
                return new CartaoCredito(numero, valor, numeroCartao, nomeTitular, bandeira, cvv, limiteDisponivel, parcelas);
            }

            return new CartaoCredito(numero, valor, numeroCartao, nomeTitular, bandeira, cvv, limiteDisponivel);
        }

        System.out.println("Opção inválida!");
        return null;
    }
}
