public class Pix extends Pagamento {

    private String chavePix;

    public Pix(int numeroPagamento, double valor, String chavePix) {
        super(numeroPagamento, valor);
        this.chavePix = chavePix;
    }

    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public boolean realizarPagamento() {
        if (getValor() <= 0) {
            System.out.println("Erro: o valor do pagamento deve ser maior que zero.");
            setStatus("RECUSADO");
            return false;
        }

        if (chavePix == null || chavePix.trim().isEmpty()) {
            System.out.println("Erro: é necessário informar a chave PIX.");
            setStatus("RECUSADO");
            return false;
        }

        setStatus("APROVADO");
        System.out.println("Pagamento via PIX aprovado com sucesso!");
        return true;
    }

    @Override
    public void mostrarPagamento() {
        System.out.println("----- Pagamento via PIX -----");
        exibirDadosComuns();
        System.out.println("Chave PIX: " + chavePix);
        System.out.println("------------------------------");
    }
}
