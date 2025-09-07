
import java.util.ArrayList;
import java.util.List;

public class Poli04 {

    public static void main(String[] args) {
        List<Pagamento> pagamentos = new ArrayList<>();
        pagamentos.add(new PagamentoCartaoCredito(1000, 5));
        pagamentos.add(new PagamentoBoleto(1000, 10));

        for (Pagamento pagamento : pagamentos) {
            System.out.println("Valor final do pagamento: R$ " + pagamento.calcularValor());
        }
    }

}
