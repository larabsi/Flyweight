import java.util.ArrayList;
import java.util.List;

public class Pizzaria {

    private List<Pizza> pizzas = new ArrayList<>();

    public void cadastrar(String tamanho, String nomeSabor) {
        Sabor sabor = SaborFactory.getSabor(nomeSabor);
        Pizza pizza = new Pizza(tamanho, sabor);
        pizzas.add(pizza);
    }

    public List<String> obterPizzas() {
        List<String> saida = new ArrayList<String>();
        for (Pizza pizza : this.pizzas) {
            saida.add(pizza.obterPizza());
        }
        return saida;
    }
}
