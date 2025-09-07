class PagamentoCartaoCredito extends Pagamento {
    private double taxa; // taxa de cartão em %

    public PagamentoCartaoCredito(double valor, double taxa) {
        super(valor);
        this.taxa = taxa;
    }

    @Override
    public double calcularValor() {
        // Valor final inclui taxa
        return valor + (valor * taxa / 100);
    }
}
