public abstract class Cartao extends Pagamento {

    private String numeroCartao;
    private String nomeTitular;
    private String bandeira;
    private String cvv;

    public Cartao(int numeroPagamento, double valor, String numeroCartao, String nomeTitular, String bandeira, String cvv) {
        super(numeroPagamento, valor);
        this.numeroCartao = numeroCartao;
        this.nomeTitular = nomeTitular;
        this.bandeira = bandeira;
        this.cvv = cvv;
    }

    public String getNumeroCartao() {
        return numeroCartao;
    }

    public void setNumeroCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public String getBandeira() {
        return bandeira;
    }

    public void setBandeira(String bandeira) {
        this.bandeira = bandeira;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }

    protected boolean dadosCartaoValidos() {
        return numeroCartao != null && !numeroCartao.trim().isEmpty()
                && nomeTitular != null && !nomeTitular.trim().isEmpty()
                && bandeira != null && !bandeira.trim().isEmpty()
                && cvv != null && !cvv.trim().isEmpty();
    }

    protected void exibirDadosCartao() {
        System.out.println("Número do cartão: " + numeroCartao);
        System.out.println("Titular: " + nomeTitular);
        System.out.println("Bandeira: " + bandeira);
    }
}
