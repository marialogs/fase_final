import java.util.ArrayList;

public class Loja {

    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Pagamento> pagamentos;

    private int proximoNumeroPagamento = 1;

    public Loja() {
        this.funcionarios = new ArrayList<>();
        this.pagamentos = new ArrayList<>();
    }

    public boolean adicionarFuncionario(Funcionario funcionario) {
        for (Funcionario f : funcionarios) {
            if (f.getId() == funcionario.getId()) {
                System.out.println("Já existe um funcionário cadastrado com o ID " + funcionario.getId() + ".");
                return false;
            }
        }
        funcionarios.add(funcionario);
        System.out.println("Funcionário cadastrado com sucesso!");
        return true;
    }

    public void listarFuncionarios() {
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
            return;
        }
        for (Funcionario f : funcionarios) {
            f.mostrarDados();
        }
    }

    public Funcionario buscarFuncionarioPorId(int id) {
        for (Funcionario f : funcionarios) {
            if (f.getId() == id) {
                return f;
            }
        }
        return null;
    }

    public Funcionario autenticar(int id, String senha) {
        for (Funcionario f : funcionarios) {
            if (f.getId() == id && f.getSenha().equals(senha)) {
                return f;
            }
        }
        return null;
    }

    public ArrayList<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public int gerarNumeroPagamento() {
        return proximoNumeroPagamento++;
    }

    public void adicionarPagamento(Pagamento pagamento) {
        pagamentos.add(pagamento);
    }

    public void listarPagamentos() {
        if (pagamentos.isEmpty()) {
            System.out.println("Nenhum pagamento registrado.");
            return;
        }
        for (Pagamento p : pagamentos) {
            p.mostrarPagamento();
        }
    }

    public void gerarRelatorioVendas() {
        System.out.println("\n===== RELATÓRIO DE VENDAS =====");

        double total = 0;
        int quantidade = 0;

        for (Pagamento p : pagamentos) {
            if (p.getStatus().equals("APROVADO")) {
                p.mostrarPagamento();
                total += p.getValor();
                quantidade++;
            }
        }

        if (quantidade == 0) {
            System.out.println("Nenhuma venda aprovada até o momento.");
        } else {
            System.out.println("Quantidade de vendas: " + quantidade);
            System.out.printf("Total de vendas: R$ %.2f%n", total);
        }

        System.out.println("================================");
    }

    public ArrayList<Pagamento> getPagamentos() {
        return pagamentos;
    }
}
