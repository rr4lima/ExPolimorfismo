
import java.util.ArrayList;
import java.util.List;

public class Poli03 {

    public static void main(String[] args) {
        List<ContaBancaria> contas = new ArrayList<>();
        contas.add(new ContaCorrente("João", 1000, 500));
        contas.add(new ContaPoupanca("Maria", 2000));

       
        contas.get(0).sacar(1200); 
        contas.get(1).sacar(2500); 
        contas.get(0).depositar(300);
        contas.get(1).depositar(500);

        System.out.println("\nSaldos finais:");
        for (ContaBancaria conta : contas) {
            conta.exibirSaldo();
        }

    }
}
