public class CartaoCredito extends Cartao {

    private double limiteDisponivel;
    private int quantidadeParcelas;

    public CartaoCredito(int numeroPagamento, double valor, String numeroCartao, String nomeTitular, String bandeira, String cvv, double limiteDisponivel, int quantidadeParcelas) {
        super(numeroPagamento, valor, numeroCartao, nomeTitular, bandeira, cvv);
        this.limiteDisponivel = limiteDisponivel;
        this.quantidadeParcelas = quantidadeParcelas;
    }

    public CartaoCredito(int numeroPagamento, double valor, String numeroCartao, String nomeTitular, String bandeira, String cvv, double limiteDisponivel) {
        this(numeroPagamento, valor, numeroCartao, nomeTitular, bandeira, cvv, limiteDisponivel, 1);
    }

    public double getLimiteDisponivel() {
        return limiteDisponivel;
    }

    public void setLimiteDisponivel(double limiteDisponivel) {
        this.limiteDisponivel = limiteDisponivel;
    }

    public int getQuantidadeParcelas() {
        return quantidadeParcelas;
    }

    public void setQuantidadeParcelas(int quantidadeParcelas) {
        this.quantidadeParcelas = quantidadeParcelas;
    }

    @Override
    public boolean realizarPagamento() {
        if (getValor() <= 0) {
            System.out.println("Erro: o valor do pagamento deve ser maior que zero.");
            setStatus("RECUSADO");
            return false;
        }

        if (!dadosCartaoValidos()) {
            System.out.println("Erro: os dados do cartão devem ser informados.");
            setStatus("RECUSADO");
            return false;
        }

        if (getValor() > limiteDisponivel) {
            System.out.println("Erro: limite insuficiente para realizar a compra.");
            setStatus("RECUSADO");
            return false;
        }

        limiteDisponivel -= getValor();
        setStatus("APROVADO");
        System.out.println("Pagamento no cartão de crédito aprovado com sucesso!");
        return true;
    }

    @Override
    public void mostrarPagamento() {
        System.out.println("----- Pagamento no Cartão de Crédito -----");
        exibirDadosComuns();
        exibirDadosCartao();
        System.out.printf("Limite disponível: R$ %.2f%n", limiteDisponivel);

        if (quantidadeParcelas > 1) {
            double valorParcela = getValor() / quantidadeParcelas;
            System.out.println("Quantidade de parcelas: " + quantidadeParcelas);
            System.out.printf("Valor de cada parcela: R$ %.2f%n", valorParcela);
        } else {
            System.out.println("Pagamento à vista");
        }

        System.out.println("---------------------------------------------");
    }
}
