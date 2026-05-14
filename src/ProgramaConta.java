public class ProgramaConta {
    public static void main(String[] args) {
        Conta conta1 = new Conta();

        conta1.setTitular("Carlos Vitor");
        conta1.setNumero(1);
        conta1.setSaldo(50);

        System.out.println("Titular: " + conta1.getTitular());
        System.out.println("Número da conta: " + conta1.getNumero());
        System.out.println("Saldo: " + conta1.getSaldo());

        conta1.sacar(25);
        conta1.depositar(230);

    }
}