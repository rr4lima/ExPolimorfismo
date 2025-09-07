class PagamentoBoleto extends Pagamento {
    private double desconto; // desconto em %

    public PagamentoBoleto(double valor, double desconto) {
        super(valor);
        this.desconto = desconto;
    }

    @Override
    public double calcularValor() {
        // Valor final com desconto
        return valor - (valor * desconto / 100);
    }
}
