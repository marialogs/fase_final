public class Boleto extends Pagamento {

    private String codigoBarras;

    public Boleto(int numeroPagamento, double valor, String codigoBarras) {
        super(numeroPagamento, valor);
        this.codigoBarras = codigoBarras;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    @Override
    public boolean realizarPagamento() {
        if (getValor() <= 0) {
            System.out.println("Erro: o valor do pagamento deve ser maior que zero.");
            setStatus("RECUSADO");
            return false;
        }

        if (codigoBarras == null || codigoBarras.trim().isEmpty()) {
            System.out.println("Erro: é necessário informar o código de barras.");
            setStatus("RECUSADO");
            return false;
        }

        setStatus("APROVADO");
        System.out.println("Pagamento via Boleto aprovado com sucesso!");
        return true;
    }

    @Override
    public void mostrarPagamento() {
        System.out.println("----- Pagamento via Boleto -----");
        exibirDadosComuns();
        System.out.println("Código de barras: " + codigoBarras);
        System.out.println("---------------------------------");
    }
}
