public class Pizza {
    private String tamanho;
    private Sabor sabor;

    public Pizza(String tamanho, Sabor sabor) {
        this.tamanho=tamanho;
        this.sabor = sabor;
    }

    public String obterPizza() {
        return "Pizza{" +
                "tamanho='" + this.tamanho + '\'' +
                ", sabor='" + sabor.getSabor() + '\'' +
                '}';
    }
}
