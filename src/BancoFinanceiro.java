import java.util.Scanner;

public class BancoFinanceiro implements IBancoFinanceiro{
    Scanner leia = new Scanner(System.in);
    //atributos

    private String nome;
    private int dataNascimento;
    private String cpf;
    private String lugarResidencia;
    private float saldo;

    public BancoFinanceiro(String nome, int dataNascimento, String cpf, String lugarResidencia) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.cpf = cpf;
        this.lugarResidencia = lugarResidencia;
        this.saldo = 0;
    }

    //metodos

    public void depositoDinheiro(){
        System.out.println("Deseja depositar quanto?");
        float deposito = leia.nextFloat();
        setSaldo(getSaldo() + deposito);
        System.out.println("Você depositou " + deposito + " R$!");
        System.out.println("Seu novo saldo é: " + getSaldo() + " R$");
    }
    public void sacarDinheiro(){
        System.out.println("Seu saldo atual é: " + getSaldo() + " R$");
        System.out.println("Deseja sacar quanto?");
        float sacar = leia.nextFloat();
        if (sacar <= getSaldo()) {
            setSaldo(getSaldo() - sacar);
            System.out.println("Você sacou " + sacar + " R$ da sua conta!");
            System.out.println("Seu saldo restante é: " + getSaldo() + " R$");
        } else {
            System.out.println("ERRO: Saldo insuficiente!");
            System.out.println("Você tentou sacar " + sacar + " R$ mas só tem " + getSaldo() + " R$ disponíveis.");
        }
    }
    public void status(){
        System.out.println("O estado da sua conta: ");
        System.out.println("Nome: " + getNome());
        System.out.println("Saldo: " + getSaldo());
    }




    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(int dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getLugarResidencia() {
        return lugarResidencia;
    }

    public void setLugarResidencia(String lugarResidencia) {
        this.lugarResidencia = lugarResidencia;
    }
    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }
}