public class OperadorCaixa extends Funcionario {

    private int numeroCaixa;
    private String statusCaixa;

    public OperadorCaixa(int id, String nome, String cpf, double salario, String senha, int numeroCaixa) {
        super(id, nome, cpf, salario, senha, "Operador de Caixa");
        this.numeroCaixa = numeroCaixa;
        this.statusCaixa = "FECHADO";
    }

    public int getNumeroCaixa() {
        return numeroCaixa;
    }

    public void setNumeroCaixa(int numeroCaixa) {
        this.numeroCaixa = numeroCaixa;
    }

    public String getStatusCaixa() {
        return statusCaixa;
    }

    public void abrirCaixa() {
        if (statusCaixa.equals("ABERTO")) {
            System.out.println("O caixa " + numeroCaixa + " já está aberto.");
            return;
        }
        this.statusCaixa = "ABERTO";
        System.out.println("Caixa " + numeroCaixa + " aberto com sucesso.");
    }

    public void fecharCaixa() {
        if (statusCaixa.equals("FECHADO")) {
            System.out.println("O caixa " + numeroCaixa + " já está fechado.");
            return;
        }
        this.statusCaixa = "FECHADO";
        System.out.println("Caixa " + numeroCaixa + " fechado com sucesso.");
    }

    @Override
    public void mostrarDados() {
        System.out.println("----- Dados do Operador de Caixa -----");
        exibirDadosComuns();
        System.out.println("Número do caixa: " + numeroCaixa);
        System.out.println("Status do caixa: " + statusCaixa);
        System.out.println("---------------------------------------");
    }
}
