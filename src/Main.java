public class Main {
    public static void main(String[] args) {
        BancoFinanceiro Pedro = new BancoFinanceiro("Pedro Henrique Sanson", 13032007, "830.550.832-91", "Garibaldi");
        Pedro.depositoDinheiro();
        Pedro.status();
        Pedro.sacarDinheiro();
        Pedro.status();

        BancoFinanceiro Luan = new BancoFinanceiro("Luan", 13032007, "830.550.832-91", "Garibaldi");
        Luan.depositoDinheiro();
        Luan.status();
        Luan.sacarDinheiro();
        Luan.status();

    }
}