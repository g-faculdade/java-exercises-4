public class Evento {

    private String nome;
    private String data;
    private float precoIngresso;
    private int qtdIngressos;
    private int qtdIngressosVendidos;

    public String getNome() {
        return nome;
    }

    public String getData() {
        return data;
    }

    public float getPrecoIngresso() {
        return precoIngresso;
    }

    public int getQtdIngressos() {
        return qtdIngressos;
    }

    public int getQtdIngressosVendidos() {
        return qtdIngressosVendidos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setPrecoIngresso(float precoIngresso) {
        this.precoIngresso = precoIngresso;
    }

    public void setQtdIngressos(int qtdIngressos) {
        this.qtdIngressos = qtdIngressos;
    }

    public boolean venderIngresso(int quantidade) {

        if (quantidade <= 0) {
            System.out.println("Quantidade inválida!");
            return false;
        }

        int disponiveis = qtdIngressos - qtdIngressosVendidos;

        if (quantidade <= disponiveis) {
            qtdIngressosVendidos += quantidade;
            System.out.println("Venda realizada!");
            return true;
        } else {
            System.out.println("Ingressos insuficientes!");
            return false;
        }
    }

    public float verArrecadacao() {
        return qtdIngressosVendidos * precoIngresso;
    }
}