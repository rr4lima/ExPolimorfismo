
import java.util.ArrayList;
import java.util.List;


public class Poli02 {

    public static void main(String[] args) {
         List<Animal> animais = new ArrayList<>();
        animais.add(new Cachorro());
        animais.add(new Gato());
        animais.add(new Passaro());

        // Usando polimorfismo para chamar métodos
        for (Animal animal : animais) {
            animal.emitirSom();
            animal.mover();
            System.out.println(); // linha em branco para separar
        }
    }
    
}
