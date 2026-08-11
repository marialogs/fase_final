public class Gerente extends Funcionario {

    private String setor;
    private double bonus;

    public Gerente(int id, String nome, String cpf, double salario, String senha, String setor, double bonus) {
        super(id, nome, cpf, salario, senha, "Gerente");
        this.setor = setor;
        this.bonus = bonus;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public void mostrarDados() {
        System.out.println("----- Dados do Gerente -----");
        exibirDadosComuns();
        System.out.println("Setor: " + setor);
        System.out.printf("Bônus: R$ %.2f%n", bonus);
        System.out.println("-----------------------------");
    }
}
