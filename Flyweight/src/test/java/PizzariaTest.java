import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class PizzariaTest {
    @Test
    void deveRetornarPizzas() {
        Pizzaria pizzaria = new Pizzaria();
        pizzaria.cadastrar("pequena", "Calabresa");
        pizzaria.cadastrar("grande", "Portuguesa");
        pizzaria.cadastrar("media", "Calabresa");
        pizzaria.cadastrar("pequena", "Bacon");

        List<String> saida = Arrays.asList(
                "Pizza{tamanho='pequena', sabor='Calabresa'}",
                "Pizza{tamanho='grande', sabor='Portuguesa'}",
                "Pizza{tamanho='media', sabor='Calabresa'}",
                "Pizza{tamanho='pequena', sabor='Bacon'}");

        assertEquals(saida, pizzaria.obterPizzas());
    }

    @Test
    void deveRetornarTotalCidades() {
        Pizzaria pizzaria = new Pizzaria();
        pizzaria.cadastrar("pequena", "Calabresa");
        pizzaria.cadastrar("grande", "Portuguesa");
        pizzaria.cadastrar("media", "Calabresa");
        pizzaria.cadastrar("pequena", "Bacon");

        assertEquals(3, SaborFactory.getTotalSabores());
    }

}
