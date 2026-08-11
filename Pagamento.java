public abstract class Pagamento {

    private int numeroPagamento;
    private double valor;
    private String status;

    public Pagamento(int numeroPagamento, double valor) {
        this.numeroPagamento = numeroPagamento;
        this.valor = valor;
        this.status = "PENDENTE";
    }

    public int getNumeroPagamento() {
        return numeroPagamento;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    protected void exibirDadosComuns() {
        System.out.println("Número: " + numeroPagamento);
        System.out.printf("Valor: R$ %.2f%n", valor);
        System.out.println("Status: " + status);
    }

    public abstract boolean realizarPagamento();

    public abstract void mostrarPagamento();
}