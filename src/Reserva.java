import java.time.LocalDate;

public class Reserva {
    private String nomeCliente;
    private int numeroPessoas;
    private LocalDate dateReserva;
    private double valorReserva;

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public int getNumeroPessoas() {
        return numeroPessoas;
    }

    public void setNumeroPessoas(int numeroPessoas) {
        this.numeroPessoas = numeroPessoas;
    }

    public LocalDate getDateReserva() {
        return dateReserva;
    }

    public void setDateReserva(LocalDate dateReserva) {
        this.dateReserva = dateReserva;
    }

    public double getValorReserva() {
        return valorReserva;
    }

    public void setValorReserva(double valorReserva) {
        this.valorReserva = valorReserva;
    }

    public double calcularValorTotal(){
        return valorReserva * numeroPessoas;
    }

    public void exibirReserva(){
        System.out.println("Nome: " + nomeCliente);
        System.out.println("Data da Reseva: " + dateReserva);
        System.out.println("Valor da Reserva: " + calcularValorTotal());
    }
}
