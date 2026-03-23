import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Exercicio 1
        ContaBancaria conta = new ContaBancaria(123, "Gustavo", 1000);

        conta.depositar(500);
        conta.sacar(200);

        System.out.println("Titular: " + conta.getNomeTitular());
        System.out.println("Numero da Conta: " + conta.getNumeroConta());
        System.out.println("Saldo: " + conta.getSaldo());

        System.out.println("--------------------------------");

        // Exercicio 3
        Reserva reserva = new Reserva();

        reserva.setValorReserva(250);
        reserva.setNumeroPessoas(20);

        reserva.setNomeCliente("Gustavo");
        reserva.setDateReserva(LocalDate.of(2004,2,2));

        reserva.exibirReserva();

        System.out.println("--------------------------------");

        // Exercicio 3
        Evento evento = new Evento();

        evento.setNome("Show");
        evento.setData("23/03/2026 20:00");
        evento.setPrecoIngresso(50);
        evento.setQtdIngressos(100);

        evento.venderIngresso(30);
        evento.venderIngresso(50);
        evento.venderIngresso(30); // vai falhar

        System.out.println("Vendidos: " + evento.getQtdIngressosVendidos());
        System.out.println("Arrecadação: " + evento.verArrecadacao());
    }
}