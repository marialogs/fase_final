public class CartaoDebito extends Cartao {

    private double saldoDisponivel;
    private String senha;

    public CartaoDebito(int numeroPagamento, double valor, String numeroCartao, String nomeTitular, String bandeira, String cvv, double saldoDisponivel, String senha) {
        super(numeroPagamento, valor, numeroCartao, nomeTitular, bandeira, cvv);
        this.saldoDisponivel = saldoDisponivel;
        this.senha = senha;
    }

    public double getSaldoDisponivel() {
        return saldoDisponivel;
    }

    public void setSaldoDisponivel(double saldoDisponivel) {
        this.saldoDisponivel = saldoDisponivel;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public boolean realizarPagamento() {
        if (getValor() <= 0) {
            System.out.println("Erro: o valor do pagamento deve ser maior que zero.");
            setStatus("RECUSADO");
            return false;
        }

        if (!dadosCartaoValidos() || senha == null || senha.trim().isEmpty()) {
            System.out.println("Erro: os dados do cartão devem ser informados.");
            setStatus("RECUSADO");
            return false;
        }

        if (getValor() > saldoDisponivel) {
            System.out.println("Erro: saldo insuficiente para realizar a compra.");
            setStatus("RECUSADO");
            return false;
        }

        saldoDisponivel -= getValor();
        setStatus("APROVADO");
        System.out.println("Pagamento no cartão de débito aprovado com sucesso!");
        return true;
    }

    @Override
    public void mostrarPagamento() {
        System.out.println("----- Pagamento no Cartão de Débito -----");
        exibirDadosComuns();
        exibirDadosCartao();
        System.out.printf("Saldo disponível: R$ %.2f%n", saldoDisponivel);
        System.out.println("-------------------------------------------");
    }
}
